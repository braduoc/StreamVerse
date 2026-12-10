package cl.duoc.jv0101.streamverse.catalogo;

import org.junit.jupiter.api.Test;
import cl.duoc.jv0101.streamverse.catalogo.config.OpenApiConfig;

import static org.assertj.core.api.Assertions.assertThat;

class OpenApiConfigTest {

    @Test
    void beanOpenApiGenerado() {
        assertThat(new OpenApiConfig().customOpenAPI()).isNotNull();
    }
}
