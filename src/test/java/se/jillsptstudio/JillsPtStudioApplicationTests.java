package se.jillsptstudio;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import se.jillsptstudio.security.TestJwtDecoderConfig;

@SpringBootTest
@Import(TestJwtDecoderConfig.class)
class JillsPtStudioApplicationTests {

    @Test
    void contextLoads() {
    }

}
