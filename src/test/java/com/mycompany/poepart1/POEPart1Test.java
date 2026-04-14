package com.mycompany.poepart1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class POEPart1Test {

    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private final InputStream originalIn = System.in;

    @BeforeEach
    void setUp() {
        outputStream.reset();
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
        System.setIn(originalIn);
    }

    // Helper method to simulate console input
    private void provideInput(String data) {
        InputStream testInput = new ByteArrayInputStream(data.getBytes());
        System.setIn(testInput);
    }

    // ====================== FIRST & LAST NAMES ======================

    @Test
    @DisplayName("Should accept valid first and last names")
    void testValidFirstAndLastNames() {
        provideInput("Tshepo\nMokoena\n");

        Scanner scanner = new Scanner(System.in);
        String fullName = POEPart1.getValidFirstAndLastNames(scanner);

        assertEquals("Tshepo Mokoena", fullName);
        assertTrue(outputStream.toString().contains("Names captured successfully"));
    }

    @Test
    @DisplayName("Should reject empty first name and re-prompt")
    void testEmptyFirstNameIsRejected() {
        provideInput("\nTshepo\nMokoena\n");   // empty first name → valid second attempt

        Scanner scanner = new Scanner(System.in);
        String fullName = POEPart1.getValidFirstAndLastNames(scanner);

        assertEquals("Tshepo Mokoena", fullName);
        assertTrue(outputStream.toString().contains("First name cannot be empty"));
    }

    @Test
    @DisplayName("Should reject names containing numbers or invalid characters")
    void testInvalidCharactersInNames() {
        provideInput("Tshepo123\nTshepo\nMokoena\n");

        Scanner scanner = new Scanner(System.in);
        String fullName = POEPart1.getValidFirstAndLastNames(scanner);

        assertEquals("Tshepo Mokoena", fullName);
        assertTrue(outputStream.toString().contains("can only contain letters"));
    }

    // ====================== USERNAME ======================

    @Test
    @DisplayName("Should accept valid username (with underscore, <=5 chars)")
    void testValidUsername() {
        provideInput("tshe_o\n");

        Scanner scanner = new Scanner(System.in);
        String username = POEPart1.getValidUsername(scanner);

        assertEquals("tshe_o", username);
        assertTrue(outputStream.toString().contains("Username captured successfully"));
    }

    @Test
    @DisplayName("Should reject username longer than 5 characters")
    void testUsernameTooLong() {
        provideInput("tshepo123\ntshe_o\n");

        Scanner scanner = new Scanner(System.in);
        String username = POEPart1.getValidUsername(scanner);

        assertEquals("tshe_o", username);
        assertTrue(outputStream.toString().contains("Username too long"));
    }

    @Test
    @DisplayName("Should reject username without underscore")
    void testUsernameMustContainUnderscore() {
        provideInput("tshepo\nuser_ts\n");

        Scanner scanner = new Scanner(System.in);
        String username = POEPart1.getValidUsername(scanner);

        assertEquals("user_ts", username);
        assertTrue(outputStream.toString().contains("must contain an underscore"));
    }

    // ====================== PASSWORD ======================

    @Test
    @DisplayName("Should accept strong valid password")
    void testValidPassword() {
        provideInput("Pass123!\n");

        Scanner scanner = new Scanner(System.in);
        String password = POEPart1.getValidPassword(scanner);

        assertEquals("Pass123!", password);
        assertTrue(outputStream.toString().contains("Password captured successfully"));
    }

    @Test
    @DisplayName("Should reject password shorter than 8 characters")
    void testShortPasswordRejected() {
        provideInput("Pass12!\nPass12345!\n");

        Scanner scanner = new Scanner(System.in);
        String password = POEPart1.getValidPassword(scanner);

        assertTrue(outputStream.toString().contains("at least 8 characters"));
    }

    // ====================== SOUTH AFRICAN PHONE ======================

    @Test
    @DisplayName("Should accept valid South African phone number starting with +27")
    void testValidSouthAfricanPhone() {
        provideInput("+27831234567\n");

        Scanner scanner = new Scanner(System.in);
        String phone = POEPart1.getValidSouthAfricanPhone(scanner);

        assertEquals("+27831234567", phone);
        assertTrue(outputStream.toString().contains("Cell phone number successfully added"));
    }

    @Test
    @DisplayName("Should reject phone number not starting with +27")
    void testPhoneMustStartWithPlus27() {
        provideInput("0831234567\n+27831234567\n");

        Scanner scanner = new Scanner(System.in);
        String phone = POEPart1.getValidSouthAfricanPhone(scanner);

        assertEquals("+27831234567", phone);
        assertTrue(outputStream.toString().contains("must start with South African country code"));
    }

    @Test
    @DisplayName("Should reject phone number with non-digits after +27")
    void testPhoneWithNonDigitsRejected() {
        provideInput("+27abc12345\n+27831234567\n");

        Scanner scanner = new Scanner(System.in);
        String phone = POEPart1.getValidSouthAfricanPhone(scanner);

        assertEquals("+27831234567", phone);
        assertTrue(outputStream.toString().contains("should contain only digits"));
    }
}