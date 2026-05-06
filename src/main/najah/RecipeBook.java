package main.najah;
import java.util.ArrayList;

public class RecipeBook {
    ArrayList<String> recipes = new ArrayList<>();

    public void addRecipe(String recipe) {
        if(recipe == null) {
            throw new IllegalArgumentException();
        }
        recipes.add(recipe);
    }

    public boolean contains(String recipe) {
        return recipes.contains(recipe);
    }
}