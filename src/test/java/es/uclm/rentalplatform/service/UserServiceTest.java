package es.uclm.rentalplatform.service;

import es.uclm.rentalplatform.domain.Role;
import es.uclm.rentalplatform.domain.User;
import es.uclm.rentalplatform.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Pruebas de regresión de la validación del correo electrónico en el registro
 * de usuarios (INC-09, java:S5852).
 */
class UserServiceTest {

    private static final String MENSAJE_FORMATO_INVALIDO =
            "El correo electrónico no tiene un formato válido.";

    private UserRepository repository;
    private UserService service;

    @BeforeEach
    void setUp() {
        // ARRANGE común: repositorio y codificador simulados
        repository = mock(UserRepository.class);
        PasswordEncoder encoder = mock(PasswordEncoder.class);
        when(encoder.encode(any())).thenReturn("hash");
        when(repository.existsByEmail(any())).thenReturn(false);
        when(repository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));
        service = new UserService(repository, encoder);
    }

    private User usuarioConEmail(String email) {
        return new User("Ana", email, "password123", Role.TENANT);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "ana@uclm.es",
            "a.b@sub.dominio.com",
            "ana-garcia_1@alu.uclm.es"
    })
    void registrarUsuarioConEmailValido(String email) {
        // ACT
        User resultado = service.register(usuarioConEmail(email));

        // ASSERT
        assertEquals(email, resultado.getEmail());
        verify(repository).save(any(User.class));
    }

    @Test
    void normalizarEmailConMayusculasYEspacios() {
        // ACT
        User resultado = service.register(usuarioConEmail("  Ana@UCLM.es  "));

        // ASSERT
        assertEquals("ana@uclm.es", resultado.getEmail());
    }

    @Test
    void aceptarEmailDeLongitudMaxima() {
        // ARRANGE: 246 + 8 = 254 caracteres
        String email = "a".repeat(246) + "@uclm.es";

        // ACT
        User resultado = service.register(usuarioConEmail(email));

        // ASSERT
        assertEquals(254, resultado.getEmail().length());
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "anauclm.es",
            "ana@",
            "@uclm.es",
            "ana@uclm",
            "ana garcia@uclm.es",
            "ana@@uclm.es",
            "ana@uclm@es.com"
    })
    void rechazarEmailConFormatoInvalido(String email) {
        // ACT
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.register(usuarioConEmail(email)));

        // ASSERT
        assertEquals(MENSAJE_FORMATO_INVALIDO, ex.getMessage());
        verify(repository, never()).save(any(User.class));
    }
}
