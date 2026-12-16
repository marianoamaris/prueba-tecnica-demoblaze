package demoblaze.api;

import com.intuit.karate.Results;
import com.intuit.karate.Runner;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Ejecuta todos los .feature de demoblaze/api y falla el build si algún escenario falla. */
class DemoblazeApiTest {

    @Test
    void pruebasSignupYLogin() {
        Results resultados = Runner.path("classpath:demoblaze/api")
                .outputCucumberJson(true)
                .parallel(1);
        assertEquals(0, resultados.getFailCount(), resultados.getErrorMessages());
    }
}
