package com.example.LinkedIn.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.LinkedIn.Entity.Alumni;
import com.example.LinkedIn.repository.AlumniRepository;
import com.example.LinkedIn.service.AlumniService;
import com.example.LinkedIn.service.PhantomBusterService;

@ExtendWith(MockitoExtension.class)
class AlumniServiceTest {

    @Mock
    private PhantomBusterService phantomBusterService;

    @Mock
    private AlumniRepository alumniRepository;

    @InjectMocks
    private AlumniService alumniService;

    @Test
    void testGetAllAlumni() {
        when(alumniRepository.findAll()).thenReturn(List.of(new Alumni()));

        List<Alumni> result = alumniService.getAllAlumni();

        assertEquals(1, result.size());
    }
}
