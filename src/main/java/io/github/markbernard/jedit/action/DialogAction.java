/**
 * The MIT License (MIT)
 * Copyright (c) 2026 Mark Bernard
 * 
 * Permission is hereby granted, free of charge, to any person obtaining a copy of 
 * this software and associated documentation files (the "Software"), to deal in the 
 * Software without restriction, including without limitation the rights to use, copy, 
 * modify, merge, publish, distribute, sublicense, and/or sell copies of the Software, 
 * and to permit persons to whom the Software is furnished to do so, subject to the following conditions:
 * 
 * The above copyright notice and this permission notice shall be included in all copies or 
 * substantial portions of the Software.
 * 
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, 
 * INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR 
 * PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE 
 * FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR 
 * OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
package io.github.markbernard.jedit.action;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;
import javax.swing.JDialog;
import javax.swing.KeyStroke;

import io.github.markbernard.jedit.JEdit;
import io.github.markbernard.jedit.Translations;
import io.github.markbernard.jedit.dialog.SearchDialog;

/**
 * Containing class for all actions for dialogs.
 * 
 * @author Mark Bernard
 */
public class DialogAction {

    private DialogAction() {}

    /**
     * @author Mark Bernard
     */
    public static class UseRegexAction extends AbstractAction {
        private static final long serialVersionUID = 4675522254419238324L;

        /**
         * 
         */
        public UseRegexAction() {
            putValue(MNEMONIC_KEY, KeyEvent.VK_U);
            putValue(NAME, Translations.getString("DialogAction.UseRegexAction.constuctor.useregex"));
        }
        
        @Override
        public void actionPerformed(ActionEvent arg0) {
            /** provides menu controls but needs no action */
        }
        
    }

    /**
     * @author Mark Bernard
     */
    public static class MatchCaseAction extends AbstractAction {
        private static final long serialVersionUID = 4675522254419238324L;

        /**
         * 
         */
        public MatchCaseAction() {
            putValue(MNEMONIC_KEY, KeyEvent.VK_C);
            putValue(DISPLAYED_MNEMONIC_INDEX_KEY, 6);
            putValue(NAME, Translations.getString("DialogAction.MatchCaseAction.constuctor.matchcase"));
        }
        
        @Override
        public void actionPerformed(ActionEvent arg0) {
            /** provides menu controls but needs no action */
        }
        
    }

    /**
     * @author Mark Bernard
     */
    public static class WholeWordAction extends AbstractAction {
        private static final long serialVersionUID = 4675522254419238324L;

        /**
         * 
         */
        public WholeWordAction() {
            putValue(MNEMONIC_KEY, KeyEvent.VK_W);
            putValue(NAME, Translations.getString("DialogAction.WholeWordAction.constuctor.wholeword"));
        }
        
        @Override
        public void actionPerformed(ActionEvent arg0) {
            /** provides menu controls but needs no action */
        }
        
    }

    /**
     * @author Mark Bernard
     */
    public static class ReplaceAction extends AbstractAction {
        private static final long serialVersionUID = 4675522254419238324L;
        private final transient JEdit jEdit;
        private final SearchDialog searchDialog;

        /**
         * @param jEdit 
         * @param searchDialog 
         */
        public ReplaceAction(JEdit jEdit, SearchDialog searchDialog) {
            this.jEdit = jEdit;
            this.searchDialog = searchDialog;
            putValue(MNEMONIC_KEY, KeyEvent.VK_R);
            putValue(NAME, Translations.getString("DialogAction.ReplaceAction.constuctor.replace"));
        }
        
        @Override
        public void actionPerformed(ActionEvent arg0) {
            new Thread(() -> {
                jEdit.setFindTerm(searchDialog.getFindTerm());
                jEdit.setReplaceTerm(searchDialog.getReplaceTerm());
                jEdit.setUseRegex(searchDialog.isUseRegex());
                jEdit.setMatchCase(searchDialog.isMatchCase());
                jEdit.setWholeWord(searchDialog.isWholeWord());
                jEdit.performReplace();
            }, "Replace").start();
        }
    }

    /**
     * @author Mark Bernard
     */
    public static class ReplaceAllAction extends AbstractAction {
        private static final long serialVersionUID = 4675522254419238324L;
        private final transient JEdit jEdit;
        private final SearchDialog searchDialog;

        /**
         * @param jEdit 
         * @param searchDialog 
         */
        public ReplaceAllAction(JEdit jEdit, SearchDialog searchDialog) {
            this.jEdit = jEdit;
            this.searchDialog = searchDialog;
            putValue(MNEMONIC_KEY, KeyEvent.VK_A);
            putValue(DISPLAYED_MNEMONIC_INDEX_KEY, 8);
            putValue(NAME, Translations.getString("DialogAction.ReplaceAllAction.replaceall"));
        }
        
        @Override
        public void actionPerformed(ActionEvent arg0) {
            new Thread(() -> {
                jEdit.setFindTerm(searchDialog.getFindTerm());
                jEdit.setReplaceTerm(searchDialog.getReplaceTerm());
                jEdit.setUseRegex(searchDialog.isUseRegex());
                jEdit.setMatchCase(searchDialog.isMatchCase());
                jEdit.setWholeWord(searchDialog.isWholeWord());
                jEdit.replaceAll();
            }, Translations.getString("DialogAction.ReplaceAllAction.replaceall")).start();
        }
    }

    /**
     * @author Mark Bernard
     */
    public static class CancelAction extends AbstractAction {
        private static final long serialVersionUID = 4675522254419238324L;
        private final JDialog dialog;

        /**
         * @param dialog 
         */
        public CancelAction(JDialog dialog) {
            this.dialog = dialog;
            putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0));
            putValue(NAME, Translations.getString("cancel"));
        }
        
        @Override
        public void actionPerformed(ActionEvent arg0) {
            dialog.setVisible(false);
        }
    }
}
