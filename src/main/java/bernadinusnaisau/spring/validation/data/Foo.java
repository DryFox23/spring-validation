package bernadinusnaisau.spring.validation.data;

import bernadinusnaisau.spring.validation.validation.Palindrome;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Foo {

    @Palindrome
    private String bar;
}
