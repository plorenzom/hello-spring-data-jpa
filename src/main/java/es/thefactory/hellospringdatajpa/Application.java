package es.thefactory.hellospringdatajpa;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * @author Pablo Lorenzo Manzano.
 */
public class Application {

    /**
     *
     * @param args
     */
    static void main(String[] args) {
        try (
            AnnotationConfigApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(Application.class)) {
        }
    }
}
