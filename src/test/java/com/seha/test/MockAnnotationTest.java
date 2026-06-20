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
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@SpringBootTest(classes = MvcTestingExampleApplication.class)
public class MockAnnotationTest {

    @Autowired
    ApplicationContext context;

    @Autowired
    CollegeStudent collegeStudent1;

    @Autowired
    StudentGrades studentGrades;
/*
    @Mock
    private ApplicationDao applicationDao;

    @InjectMocks
    private ApplicationService applicationService;
*/

    @MockitoBean
    private ApplicationDao applicationDao;

    @Autowired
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

    @DisplayName("Find grade point average")
    @Test
    public void assertEqualsFindGPA(){
        when(applicationDao.findGradePointAverage(studentGrades.getMathGradeResults()))
                .thenReturn(14.75);

        assertEquals(14.75, applicationService.
                findGradePointAverage(collegeStudent1.getStudentGrades().getMathGradeResults()));
    }

    @DisplayName("Not Null")
    @Test
    public void testAssertNotNull(){

        when(applicationDao.checkNull(studentGrades.getMathGradeResults()))
                .thenReturn(true);

        assertNotNull(applicationService.checkNull(collegeStudent1.getStudentGrades().getMathGradeResults()),
                "should not be null"
        );
    }

    @DisplayName("Throw runtime exception")
    @Test
    public void throwRuntimeException(){
        CollegeStudent collegeStudent1 = (CollegeStudent) context.getBean("collegeStudent");

        doThrow(new RuntimeException()).when(applicationDao).checkNull(collegeStudent1);

        assertThrows(RuntimeException.class, ()-> {
            applicationService.checkNull(collegeStudent1);
        });

        verify(applicationDao, times(1)).
                checkNull(collegeStudent1);
    }


    @DisplayName("Multiple stubbing")
    @Test
    public void stubbingConsecutiveCalls(){
        CollegeStudent collegeStudent1 = (CollegeStudent) context.getBean("collegeStudent");

        String message1 = "after the first call, we won't throw exception anymore";
        when(applicationDao.checkNull(collegeStudent1))
                .thenThrow(new RuntimeException()).thenReturn(message1);

        assertThrows(RuntimeException.class, ()-> {
            applicationService.checkNull(collegeStudent1);
        });

        assertEquals(message1, applicationService.checkNull(collegeStudent1));

        verify(applicationDao, times(2)).
                checkNull(collegeStudent1);
    }

}
