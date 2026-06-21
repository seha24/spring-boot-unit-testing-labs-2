package com.seha.test;


import com.seha.component.MvcTestingExampleApplication;
import com.seha.component.models.CollegeStudent;
import com.seha.component.models.StudentGrades;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(classes = MvcTestingExampleApplication.class)
public class ReflectionTestUtilsTest {

    @Autowired
    ApplicationContext context;

    @Autowired
    CollegeStudent collegeStudent1;

    @Autowired
    StudentGrades studentGrades;

    @BeforeEach
    public void beforeEach(){

        collegeStudent1.setFirstname("John");
        collegeStudent1.setLastname("Doe");
        collegeStudent1.setEmailAddress("doe@seha.com");
        collegeStudent1.setStudentGrades(studentGrades);

        ReflectionTestUtils.setField(collegeStudent1, "id", 1);

        ReflectionTestUtils.setField(collegeStudent1,
                "studentGrades",
                new StudentGrades(Arrays.asList(17.5, 14.0, 12.75))
        );
    }

    @DisplayName("Get private field")
    @Test
    public void getPrivateField(){

        assertEquals(1, ReflectionTestUtils.getField(collegeStudent1,"id"));

    }

    @DisplayName("Invoke private method")
    @Test
    public void invokePrivateMethod(){

        assertEquals("John\t1",
                ReflectionTestUtils.invokeMethod(collegeStudent1,"getFirstNameAndId"),
                "failed to call private method with reflection"
        );

    }

}
