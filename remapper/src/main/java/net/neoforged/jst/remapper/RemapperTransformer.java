package net.neoforged.jst.remapper;

import java.nio.file.Path;
import java.util.Locale;

import com.intellij.psi.PsiFile;

import net.neoforged.jst.api.Replacements;
import net.neoforged.jst.api.SourceTransformer;
import net.neoforged.jst.api.TransformContext;
import net.neoforged.srgutils.INamedMappingFile;
import picocli.CommandLine;

public class RemapperTransformer implements SourceTransformer {
    @CommandLine.Option(names = "--remapper-mappings", required = true, description = "The location of the mappings file to use for remapping Java source")
    private Path mappings;

    @Override
    public void beforeRun(TransformContext context) {
        final String filename = mappings.getFileName().toString().toLowerCase(Locale.ROOT);
        // Only tiny for now
        if (filename.endsWith(".tiny")) {
            
        } else {
            throw new IllegalArgumentException("Unable to load " + filename + " because it is not a recognized mappings file format");
        }
    }
    
    @Override
    public void visitFile(PsiFile file, Replacements replacements) {
        
    }

}
