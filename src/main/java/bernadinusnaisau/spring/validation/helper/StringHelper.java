package bernadinusnaisau.spring.validation.helper;

import org.springframework.stereotype.Component;

@Component
public class StringHelper {

    public boolean isPalindrome(String value) {
        String reversed = new StringBuffer(value).reverse().toString();
        return reversed.equals(value);
    }
}
