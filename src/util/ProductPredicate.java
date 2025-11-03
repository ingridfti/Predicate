/* Exemplo de como usar uma interface funcional.
 A ProductPredicate é um filtro que verifica se um produto custa 100.0 ou mais. */

package util;

import java.util.function.Predicate;

import entities.Product;

public class ProductPredicate implements Predicate<Product> {

    @Override
    public boolean test(Product p) {
        return p.getPrice() >= 100.0;
    }
}