/**
 * 
 */
package io.github.markbernard.jtedit.action;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;

import io.github.markbernard.jtedit.JTEdit;

/**
 * 
 * @author Mark Bernard
 */
public class PreferencesAction extends AbstractAction {
    private static final long serialVersionUID = 6512237486679030523L;
    
    /**
     * 
     */
    public PreferencesAction() {
        putValue(MNEMONIC_KEY, KeyEvent.VK_P);
        putValue(NAME, "Preferences");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        /** provides menu controls but needs no action */
    }

    /**
     * @author Mark Bernard
     */
    public static class ConfigurationAction extends AbstractAction {
        private static final long serialVersionUID = -5711964150996442266L;
        private final transient JTEdit jTEdit;

        /**
         * @param jTEdit 
         * 
         */
        public ConfigurationAction(JTEdit jTEdit) {
            this.jTEdit = jTEdit;
            putValue(MNEMONIC_KEY, KeyEvent.VK_C);
            putValue(NAME, "Configuration");
        }
        
        @Override
        public void actionPerformed(ActionEvent e) {
            new Thread(jTEdit::editConfiguration, "Show Configuration Dialog").start();
        }
    }

    /**
     * 
     * @author Mark Bernard
     */
    public static class StylesAction extends AbstractAction {
        private static final long serialVersionUID = -5711964150996442266L;
        private final transient JTEdit jTEdit;

        /**
         * @param jTEdit 
         * 
         */
        public StylesAction(JTEdit jTEdit) {
            this.jTEdit = jTEdit;
            putValue(MNEMONIC_KEY, KeyEvent.VK_S);
            putValue(NAME, "Styles");
        }
        
        @Override
        public void actionPerformed(ActionEvent e) {
            new Thread(jTEdit::editStyles, "Show Theme Dialog").start();
        }
    }
}
