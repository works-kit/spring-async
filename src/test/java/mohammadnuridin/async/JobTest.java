package mohammadnuridin.async;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Slf4j
@SpringBootTest
class JobTest {

    @Autowired
    private Job job;

    @Test
    @SneakyThrows
    void job() {
        Thread.sleep(Duration.ofSeconds(10));
        Long value = job.getValue();
        log.info("after call job");
        assertEquals(5, value);
    }


}