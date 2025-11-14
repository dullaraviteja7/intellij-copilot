package com.yourcompany.aihybris.plugin.util;

import com.intellij.openapi.editor.Editor;
import com.intellij.openapi.project.Project;
import com.intellij.psi.PsiFile;
import com.intellij.psi.util.PsiUtilBase;
import com.yourcompany.aihybris.midlayer.dto.PluginRequest;

public class PsiUtils {

    public static PluginRequest.FileContext extractFileContext(Project project, Editor editor) {
        if (editor == null) {
            return null;
        }
        PsiFile psiFile = PsiUtilBase.getPsiFileInEditor(editor, project);
        if (psiFile == null) {
            return null;
        }

        PluginRequest.FileContext fileContext = new PluginRequest.FileContext();
        // Populate fileContext from psiFile and editor
        // fileContext.setText(psiFile.getText());
        // ... and so on
        return fileContext;
    }
}
