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
package io.github.markbernard.jtedit.action;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.nio.charset.Charset;

import javax.swing.AbstractAction;
import javax.swing.Action;

import io.github.markbernard.jtedit.ApplicationPreferences;
import io.github.markbernard.jtedit.IconGenerator;
import io.github.markbernard.jtedit.JTEdit;
import io.github.markbernard.jtedit.LanguageInfo;
import io.github.markbernard.jtedit.Translations;

/**
 * 
 */
public class DocumentAction extends AbstractAction {
    private static final long serialVersionUID = 6466036707974043765L;

    /**
     * Set up values appropriate to the Undo menu item.
     */
    public DocumentAction() {
        putValue(MNEMONIC_KEY, KeyEvent.VK_D);
        putValue(NAME, Translations.getString("DialogAction.constuctor.document"));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        /** provides menu controls but needs no action */
    }

    /**
     * @author Mark Bernard
     */
    public static class WordWrapAction extends AbstractAction {
        private static final long serialVersionUID = -7155740870533895459L;
        private static WordWrapAction instance;
        
        private final transient JTEdit jTEdit;
        private final transient ApplicationPreferences applicationPreferences = ApplicationPreferences.getInstance();

        /**
         * @param jTEdit
         * @return Single instance
         */
        public static WordWrapAction getInstance(JTEdit jTEdit) {
            if (instance == null) {
                instance = new WordWrapAction(jTEdit);
            }
            
            return instance;
        }
        
        /**
         * Set up values for the Word Wrap menu
         * 
         * @param jTEdit 
         */
        private WordWrapAction(JTEdit jTEdit) {
            this.jTEdit = jTEdit;
            putValue(Action.MNEMONIC_KEY, KeyEvent.VK_W);
            putValue(Action.NAME, Translations.getString("DialogAction.WordWrapAction.wordwrap"));
            putValue(Action.SHORT_DESCRIPTION, Translations.getString("DialogAction.WordWrapAction.constuctor.wordwrap.description"));
            putValue(Action.SMALL_ICON, new IconGenerator("/icons/WordWrapSmall" + (applicationPreferences.isWordWrap() ? "On" : "Off") + ".png").loadIcon());
            putValue(Action.LARGE_ICON_KEY, new IconGenerator("/icons/WordWrap" + (applicationPreferences.isWordWrap() ? "On" : "Off") + ".png").loadIcon());
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            new Thread(() -> {
                applicationPreferences.setWordWrap(!applicationPreferences.isWordWrap());
                putValue(Action.SMALL_ICON, new IconGenerator("/icons/WordWrapSmall" + (applicationPreferences.isWordWrap() ? "On" : "Off") + ".png").loadIcon());
                putValue(Action.LARGE_ICON_KEY, new IconGenerator("/icons/WordWrap" + (applicationPreferences.isWordWrap() ? "On" : "Off") + ".png").loadIcon());
                jTEdit.wordWrap();
            }, Translations.getString("DialogAction.WordWrapAction.wordwrap")).start();
        }
        
    }

    /**
     * 
     */
    public static class LanguageAction extends AbstractAction {
        private static final long serialVersionUID = 7931332636444460703L;
        
        /**
         * @param jTEdit
         */
        public LanguageAction() {
            putValue(MNEMONIC_KEY, KeyEvent.VK_L);
            putValue(NAME, Translations.getString("DialogAction.LanguageAction.constuctor.language"));
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            /** provides menu controls but needs no action */
        }
        
        
        /**
         * 
         */
        public static class LanguageChoiceAction extends AbstractAction {
            private static final long serialVersionUID = -6070781993396455988L;

            private final transient JTEdit jTEdit;
            private final transient LanguageInfo languageInfo;

            /**
             * @param jTEdit
             * @param languageInfo
             */
            public LanguageChoiceAction(JTEdit jTEdit, LanguageInfo languageInfo) {
                this.jTEdit = jTEdit;
                this.languageInfo = languageInfo;
                putValue(NAME, languageInfo.getName());
            }
            
            @Override
            public void actionPerformed(ActionEvent e) {
                new Thread(() -> {
                    jTEdit.setLanguage(languageInfo);
                }, "Change Language").start();
            }
        
        }
    }
    
    /**
     * 
     */
    public static class EncodingAction extends AbstractAction {
        private static final long serialVersionUID = 5811551375928838430L;
        
        /**
         * 
         */
        public EncodingAction() {
            putValue(MNEMONIC_KEY, KeyEvent.VK_E);
            putValue(NAME, Translations.getString("DialogAction.EncodingAction.constuctor.encoding"));
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            /** provides menu controls but needs no action */
        }
        
        /**
         * 
         */
        public static class CharsetAction extends AbstractAction {
            private static final long serialVersionUID = 8848351864190448190L;

            private final transient JTEdit jTEdit;
            private final transient Charset charset;

            /**
             * @param jTEdit
             * @param charset
             */
            public CharsetAction(JTEdit jTEdit, Charset charset) {
                this.jTEdit = jTEdit;
                this.charset = charset;
                putValue(NAME, charset.displayName());
            }

            @Override
            public void actionPerformed(ActionEvent e) {
                new Thread(() -> {
                    jTEdit.setCharset(charset);
                }, Translations.getString("DialogAction.EncodingAction.CharsetAction.actionPerformed.changeset", charset.displayName())).start();
            }
        }
    }
}
