package com.seha.test;

import com.seha.component.MvcTestingExampleApplication;
import com.seha.component.dao.ApplicationDao;
import com.seha.component.models.CollegeStudent;
import com.seha.component.models.StudentGrades;
import com.seha.component.service.ApplicationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;


@SpringBootTest(classes = MvcTestingExampleApplication.class)
public class MockAnnotationTest {

    @Autowired
    ApplicationContext context;

    @Autowired
    CollegeStudent collegeStudent1;

    @Autowired
    StudentGrades studentGrades;

    @Mock
    private ApplicationDao applicationDao;

    @InjectMocks
    private ApplicationService applicationService;

    @BeforeEach
    void beforeEach(){
        collegeStudent1.setFirstname("Edward");
        collegeStudent1.setLastname("Teach");
        collegeStudent1.setEmailAddress("teach@seha.com");
        collegeStudent1.setStudentGrades(studentGrades);
    }

    @DisplayName("When & Verify")
    @Test
    public void assertEqualsTestAddGrades(){
        when(applicationDao.addGradeResultsForSingleClass(studentGrades.getMathGradeResults()))
                .thenReturn(18.00);

        assertEquals(18, applicationService.
                addGradeResultsForSingleClass(collegeStudent1.getStudentGrades().getMathGradeResults())
        );

        verify(applicationDao).
                addGradeResultsForSingleClass(studentGrades.getMathGradeResults());

        //verify(applicationDao, Mockito.times(3)).addGradeResultsForSingleClass(studentGrades.getMathGradeResults());
        verify(applicationDao, times(1)).
                addGradeResultsForSingleClass(studentGrades.getMathGradeResults());
    }

}
