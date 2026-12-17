package pl.signalbus.config;

import org.junit.jupiter.api.Test;
import org.springframework.core.MethodParameter;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RestController;
import pl.signalbus.exception.DeviceNotFoundException;

import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class RestGlobalExceptionHandlerTest {

    private final MockMvc mvc = MockMvcBuilders.standaloneSetup(new TestController())
            .setControllerAdvice(new RestGlobalExceptionHandler(new ExceptionMessageResolver()))
            .build();

    @Test
    void preservesBusinessStatusAndMessage() throws Exception {
        var error = new DeviceNotFoundException(UUID.randomUUID());
        assertProblem(error, 404, Msg.get("e.basic"), error.getMessage());
    }

    @Test
    void combinesValidationErrorsWithFieldNames() throws Exception {
        var result = new BeanPropertyBindingResult(new Object(), "variable");
        result.addError(new FieldError("variable", "name", "Wymagane"));
        result.addError(new FieldError("variable", "type", "Nieznany typ"));
        var parameter = new MethodParameter(TestController.class.getDeclaredMethod("fail", Exception.class), 0);

        assertProblem(new MethodArgumentNotValidException(parameter, result), 400,
                Msg.get("e.i.illegal"), "name: Wymagane; type: Nieznany typ");
    }

    @Test
    void returnsIllegalArgumentMessage() throws Exception {
        assertProblem(new IllegalArgumentException("Nieznany typ"), 400,
                Msg.get("e.r.bad"), "Nieznany typ");
    }

    @Test
    void usesDefaultMessageForIllegalArgumentWithoutDetails() throws Exception {
        assertProblem(new IllegalArgumentException(), 400, Msg.get("e.r.bad"), Msg.get("e.i.illegal"));
    }

    @Test
    void hidesDatabaseDetailsInConflictResponse() throws Exception {
        assertProblem(new DataIntegrityViolationException("duplicate key"), 409,
                Msg.get("e.db.integrity"), Msg.get("e.db.integrity"));
    }

    @Test
    void hidesUnexpectedExceptionDetails() throws Exception {
        assertProblem(new IllegalStateException("internal details"), 500, Msg.get("e.sys"), Msg.get("e.sys"));
    }

    private void assertProblem(Exception error, int code, String title, String detail) throws Exception {
        mvc.perform(get("/test-error").requestAttr("error", error))
                .andExpect(status().is(code))
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.status").value(code))
                .andExpect(jsonPath("$.title").value(title))
                .andExpect(jsonPath("$.detail").value(detail));
    }

    @RestController
    static class TestController {
        @GetMapping("/test-error")
        void fail(@RequestAttribute("error") Exception error) throws Exception {
            throw error;
        }
    }
}
