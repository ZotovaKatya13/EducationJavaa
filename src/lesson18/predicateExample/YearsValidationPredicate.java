package lesson18.predicateExample;

import java.util.function.Predicate;

public class YearsValidationPredicate implements Predicate<String> {
    @Override
    public boolean test(String year) {
        if (year == null) {
            return false;
        }
        if (year.contains("199")) {
            return true;
        }
        if (year.contains("200")) {
            return false;
        }
        return false;
    }
}
