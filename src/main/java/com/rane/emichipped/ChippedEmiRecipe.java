package com.rane.emichipped;

import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.render.EmiTexture;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class ChippedEmiRecipe implements EmiRecipe {
    private final Identifier id;
    private final List<EmiIngredient> input;
    private final List<EmiStack> outputs;
    private final EmiRecipeCategory category;
    
    /**
     * Constructor for Chipped recipes with multiple outputs
     */
    public ChippedEmiRecipe(Identifier id, EmiRecipeCategory category, EmiIngredient input, List<EmiStack> outputs) {
        this.id = id;
        this.category = category;
        this.input = List.of(input);
        this.outputs = outputs;
    }
    
    @Override
    public EmiRecipeCategory getCategory() {
        return category;
    }
    
    @Override
    public @Nullable Identifier getId() {
        return id;
    }
    
    @Override
    public List<EmiIngredient> getInputs() {
        return input;
    }
    
    @Override
    public List<EmiStack> getOutputs() {
        return outputs;
    }
    
    @Override
    public int getDisplayWidth() {
        return 148;
    }
    
    @Override
    public int getDisplayHeight() {
        return 54;
    }
    
    @Override
    public void addWidgets(WidgetHolder widgets) {
        widgets.addSlot(input.get(0), 0, 18);
        widgets.addTexture(EmiTexture.EMPTY_ARROW, 26, 19);

        for (int i = 0; i < outputs.size(); i++) {
            int x = 58 + (i % 5) * 18;
            int y = (i / 5) * 18;
            widgets.addSlot(outputs.get(i), x, y).recipeContext(this);
        }
    }
    

    @Override
    public boolean supportsRecipeTree() {
        return true;
    }
}
