package builder;

import builder.ex1.NutritionFacts;
import builder.ex2.Calzone;
import builder.ex2.NyPizza;
import builder.ex2.Pizza;

import static builder.ex2.NyPizza.Size.SMALL;
import static builder.ex2.Pizza.Topping.HAM;
import static builder.ex2.Pizza.Topping.ONION;
import static builder.ex2.Pizza.Topping.SAUSAGE;

public class Playground {
    public static void main(String[] args) {
        //ex1
        NutritionFacts cocaCola = new NutritionFacts.Builder(240, 8)
                .calories(100)
                .sodium(35)
                .carbohydrate(27)
                .build();

        //ex2
        NyPizza.Builder nyPizzaBuilder = new NyPizza.Builder(SMALL);
        NyPizza nyPizza = nyPizzaBuilder
                .addTopping(SAUSAGE)
                .addTopping(ONION)
                .build();

        Calzone.Builder calzoneBuilder = new Calzone.Builder();
        Pizza calzone = calzoneBuilder.addTopping(HAM).sauceInside().build();
    }
}
