package cl.duoc.jv0101.streamverse.usuarios;

import org.junit.jupiter.api.Test;
import cl.duoc.jv0101.streamverse.usuarios.config.OpenApiConfig;

import static org.assertj.core.api.Assertions.assertThat;

class OpenApiConfigTest {

    @Test
    void beanOpenApiGenerado() {
        assertThat(new OpenApiConfig().customOpenAPI()).isNotNull();
    }
}
