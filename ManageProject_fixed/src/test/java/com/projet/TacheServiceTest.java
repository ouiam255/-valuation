package com.projet;

import com.projet.classes.Tache;
import com.projet.service.TacheService;
import com.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class TacheServiceTest {

    private TacheService tacheService;
    private HibernateUtil mockHibernateUtil;
    private Session mockSession;
    private Query<Tache> mockQuery;

    @BeforeEach
    void setUp() {
        mockHibernateUtil = mock(HibernateUtil.class);
        mockSession = mock(Session.class);
        mockQuery = mock(Query.class);

        tacheService = new TacheService() {
            @Override
            public Session getSession() {
                return mockSession;
            }
        };

        tacheService.sessionFactory = mockHibernateUtil;
        when(mockHibernateUtil.getSession()).thenReturn(mockSession);
    }

    @Test
    void testGetTachesRealiseesEntreDates() {
        // Données de test
        Tache tache1 = new Tache();
        tache1.setNom("Tâche 1");
        List<Tache> taches = List.of(tache1);

        // Mock Hibernate
        when(mockSession.createQuery(anyString(), eq(Tache.class))).thenReturn(mockQuery);
        when(mockQuery.getResultList()).thenReturn(taches);

        List<Tache> result = tacheService.getTachesRealiseesEntreDates();

        // Vérifications
        verify(mockSession, times(1)).createQuery(anyString(), eq(Tache.class));
        verify(mockQuery, times(1)).getResultList();

        assertEquals(1, result.size());
        assertEquals("Tâche 1", result.get(0).getNom());
    }

    @Test
    void testGetTachesPrixSuperieur1000() {
        // Données de test
        Tache tache1 = new Tache();
        tache1.setNom("Tâche 1");
        tache1.setPrix(1500);
        List<Tache> taches = List.of(tache1);

        // Mock Hibernate
        when(mockSession.createNamedQuery(anyString(), eq(Tache.class))).thenReturn(mockQuery);
        when(mockQuery.getResultList()).thenReturn(taches);

        List<Tache> result = tacheService.getTachesPrixSuperieur1000();

        // Vérifications
        verify(mockSession, times(1)).createNamedQuery(anyString(), eq(Tache.class));
        verify(mockQuery, times(1)).getResultList();

        assertEquals(1, result.size());
        assertEquals("Tâche 1", result.get(0).getNom());
    }
}
