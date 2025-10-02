package net.neoforged.jst.remapper;

import net.neoforged.jst.api.SourceTransformer;
import net.neoforged.jst.api.SourceTransformerPlugin;

public class RemapperPlugin implements SourceTransformerPlugin {

    @Override
    public String getName() {
        return "remapper";
    }

    @Override
    public SourceTransformer createTransformer() {
        return new RemapperTransformer();
    }

}
