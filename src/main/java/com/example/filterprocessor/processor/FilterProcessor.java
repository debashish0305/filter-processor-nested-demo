package com.example.filterprocessor.processor;

import com.example.filterprocessor.config.FilterProperties;
import com.example.filterprocessor.model.Person;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;


/**
 * FilterProcessor applies dynamic filtering conditions to a list of Person objects.
 * It uses Spring Expression Language (SpEL) to evaluate the conditions defined in FilterProperties.
 *
 * @author debashish
 */
@Component
public class FilterProcessor {

    private final ExpressionParser parser = new SpelExpressionParser();
    private final FilterProperties filterProperties;

    public FilterProcessor(FilterProperties filterProperties) {
        this.filterProperties = filterProperties;
    }

    public List<Person> filter(List<Person> persons) {
        return persons.stream()
                .filter(this::matchesAllConditions)
                .collect(Collectors.toList());
    }

    private boolean matchesAllConditions(Person person) {
        StandardEvaluationContext context = new StandardEvaluationContext();
        context.setRootObject(person);

        return filterProperties.getFilters().stream()
                .allMatch(condition -> {
                    Boolean result = parser.parseExpression(condition).getValue(context, Boolean.class);
                    return result != null && result;
                });
    }
}
