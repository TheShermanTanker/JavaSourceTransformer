package net.neoforged.jst.tinyremapper;

import net.neoforged.jst.api.SourceTransformer;
import net.neoforged.jst.api.SourceTransformerPlugin;

public class TinyRemapperPlugin implements SourceTransformerPlugin {

    @Override
    public String getName() {
        return "tinyremapper";
    }

    @Override
    public SourceTransformer createTransformer() {
        return new TinyRemapperTransformer();
    }

}
