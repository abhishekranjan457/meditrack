
package com.airtribe.learntrack.util;

public class IdGenerator {
    private static int studentId = 1;
    public static int nextStudentId() { return studentId++; }
}
