package bernadinusnaisau.spring.validation;

import bernadinusnaisau.spring.validation.helper.SayHello;
import jakarta.validation.ConstraintViolationException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class SayHelloTest {
    
    @Autowired
    private SayHello sayHello;

    @Test
    void testSayHelloSuccess() {
        String say = sayHello.sayHello("a");
        Assertions.assertNotNull(say);
        Assertions.assertTrue(say.length() > 0);
    }

    @Test
    void testSayHelloError() {
        Assertions.assertThrows(ConstraintViolationException.class, () -> {
            sayHello.sayHello("");
        });
    }
}
