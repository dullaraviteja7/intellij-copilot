package com.yourcompany.aihybris.plugin.actions;

import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.actionSystem.CommonDataKeys;
import com.intellij.openapi.editor.Editor;
import com.intellij.openapi.project.Project;
import com.yourcompany.aihybris.plugin.service.MidlayerCommunicator;
import com.yourcompany.aihybris.plugin.util.PsiUtils;
import org.jetbrains.annotations.NotNull;

public class ExplainCodeAction extends AnAction {

    @Override
    public void actionPerformed(@NotNull AnActionEvent e) {
        Project project = e.getProject();
        Editor editor = e.getData(CommonDataKeys.EDITOR);

        if (project == null || editor == null) {
            return;
        }

        // In a real implementation, you would get the midlayer URL from settings
        MidlayerCommunicator communicator = new MidlayerCommunicator("http://localhost:8080");

        // Create and send the request
        // communicator.sendRequest(...)
    }

    @Override
    public void update(@NotNull AnActionEvent e) {
        // Enable the action only for Java files
        Editor editor = e.getData(CommonDataKeys.EDITOR);
        e.getPresentation().setEnabledAndVisible(editor != null);
    }
}
