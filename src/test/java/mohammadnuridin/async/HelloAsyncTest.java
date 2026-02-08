package mohammadnuridin.async;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.Duration;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
@SpringBootTest
class HelloAsyncTest {

    @Autowired
    private HelloAsync helloAsync;

    @Test
    @SneakyThrows
    void hello() {
        for (int i = 0; i < 20; i++) {
            helloAsync.hello();
        }

        log.info("Call after hello()");
        Thread.sleep(Duration.ofSeconds(5));
    }

    @Test
    void helloName() throws ExecutionException, InterruptedException {
        Future<String> eko = helloAsync.hello("Eko");
        log.info("after call hell(Eko)");
        String s = eko.get();
        log.info(s);
    }
}