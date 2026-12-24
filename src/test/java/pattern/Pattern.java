package pattern;

import java.time.Instant;
import java.util.UUID;

public class Pattern {
    // Napisy są wiele krótsze niż dopuszczalne na produkcji. Należy pamiętać, żeby ustawić ich wartości, tak aby
    // operacje na ich limitach nie zwracały wartości prowadzących do błędnych testów.
    public static final int DEVICE_NAME_LENGTH_MIN = 2;
    public static final int DEVICE_NAME_LENGTH_MAX = 5;
    public static final int DEVICE_DESCRIPTION_LENGTH_MAX = 5;

    public static final int MAGISTRALA_NAME_LENGTH_MIN = 2;
    public static final int MAGISTRALA_NAME_LENGTH_MAX = 5;
    public static final int MAGISTRALA_DESCRIPTION_LENGTH_MAX = 5;

    public static final int VARIABLE_NAME_LENGTH_MIN = 2;
    public static final int VARIABLE_NAME_LENGTH_MAX = 5;
    public static final int VARIABLE_DESCRIPTION_LENGTH_MAX = 5;

    public static final UUID ID_NULL = null;
    public static final UUID ID_UNKNOWN = UUID.fromString("d14764e1-00dc-43a8-93a4-6ac26c5e1c0b");
    public static final UUID ID_DEFAULT = UUID.fromString("e5baac42-75a0-4b70-875b-86a09a1597c4");

    public static final long AUTO_INCREMENT_MAGISTRALA_FIRST = 1000L;
    public static final long AUTO_INCREMENT_VARIABLE_FIRST = 2000L;

    public static final Instant MOMENT_BEGINNING  = Instant.parse("2000-01-01T00:00:00.000000Z");
    public static final Instant MOMENT_BEFORE_ANY = Instant.parse("2019-12-31T23:59:59.999999Z");
    public static final Instant MOMENT_ANY        = Instant.parse("2020-01-01T01:01:01.000000Z");
    public static final Instant MOMENT_AFTER_ANY  = Instant.parse("2022-02-02T01:01:01.999999Z");

    public static final Instant CONSOLE__CREATE_AT = Instant.ofEpochSecond(1000L);
    public static final Instant DEVICE__USED_AT    = Instant.ofEpochSecond(1500L);
    public static final Instant DEVICE_2__USED_AT    = Instant.ofEpochSecond(1510L);
    public static final Instant CONSOLE__LAT_LOGIN = Instant.ofEpochSecond(2000L);


    public static final String ADMIN_NAME = "admin";
    public static final String ADMIN_PASSWORD = "pass";
    public static final String ADMIN_NAME_INCORRECT = "admin-incorrect";
    public static final String ADMIN_PASSWORD_INCORRECT = "pass-incorrect";

    public static final String STR_0 = "";
    public static final String STR_32 = "x".repeat(32);
    public static final String STR_63 = "x".repeat(63);
    public static final String STR_64 = "x".repeat(64);
    public static final String STR_65 = "x".repeat(65);
    public static final String STR_1024 = "x".repeat(1024);
    public static final String STR_1025 = "x".repeat(1025);
    public static final String STR_2048 = "x".repeat(2048);
    public static final String STR_2049 = "x".repeat(2049);



    // f82c10b9-4e67-4a32-891d-5b7e3c2a9460
    // 6d5a3e18-2f94-4c71-a083-7e1b9d4c6259
    // c19b7f40-5a83-4e26-9d47-8a3f6c1e5092
    // 03e398cf-b4b2-4cf4-8e5e-2ad48725ffed
    // 6ef92c80-e124-4c8f-80cf-7f6a4e906fad
    // b47552ad-6938-4bd0-9db6-f47d502cb26a
    // 3f405199-38bb-42b7-84f7-926b882bbf18
    // 3d96b179-28a5-43eb-8e6e-562a4c052ba3
    // 68fc27b4-a861-4590-b94d-5181d41e478c
    // fa312e05-3ebd-466e-a42e-c676a92793f4
}
