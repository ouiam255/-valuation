package com.projet;

import com.projet.classes.EmployeTache;
import com.projet.service.EmployeTacheService;
import com.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class EmployeTacheServiceTest {

    private EmployeTacheService employeTacheService;
    private HibernateUtil mockHibernateUtil;
    private Session mockSession;
    private Query<EmployeTache> mockQuery;

    @BeforeEach
    void setUp() {
        mockHibernateUtil = mock(HibernateUtil.class);
        mockSession = mock(Session.class);
        mockQuery = mock(Query.class);

        employeTacheService = new EmployeTacheService() {
            public Session getSession() {
                return mockSession; // Utiliser la session mockée
            }
        };

        employeTacheService.sessionFactory = mockHibernateUtil;
        when(mockHibernateUtil.getSession()).thenReturn(mockSession);
    }

    @Test
    void testFindAll() {
        // Données de test
        EmployeTache employeTache1 = new EmployeTache();
        employeTache1.setId(1);
        List<EmployeTache> employeTaches = List.of(employeTache1);

        // Mock de la query Hibernate
        when(mockSession.createQuery(anyString(), eq(EmployeTache.class))).thenReturn(mockQuery);
        when(mockQuery.getResultList()).thenReturn(employeTaches);

        List<EmployeTache> result = employeTacheService.findAll();

        // Vérifications
        verify(mockSession, times(1)).createQuery(anyString(), eq(EmployeTache.class));
        verify(mockQuery, times(1)).getResultList();

        assertEquals(1, result.size());
        assertEquals(1, result.get(0).getId());
    }
}
