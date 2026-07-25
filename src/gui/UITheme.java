package gui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.plaf.ColorUIResource;
import javax.swing.plaf.FontUIResource;

/** Shared Fluent-style defaults. Forms stay editable; this only styles standard Swing components. */
public final class UITheme {
    private UITheme() { }
    public static void apply() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            FontUIResource regular = new FontUIResource("Segoe UI", Font.PLAIN, 14);
            FontUIResource semibold = new FontUIResource("Segoe UI", Font.BOLD, 14);
            for (java.util.Enumeration<Object> e = UIManager.getDefaults().keys(); e.hasMoreElements();) {
                Object key=e.nextElement(); if (UIManager.get(key) instanceof FontUIResource) UIManager.put(key, regular);
            }
            ColorUIResource page=new ColorUIResource(Color.decode("#F5F7FA"));
            ColorUIResource card=new ColorUIResource(Color.WHITE);
            ColorUIResource primary=new ColorUIResource(Color.decode("#2563EB"));
            ColorUIResource navy=new ColorUIResource(Color.decode("#0F172A"));
            ColorUIResource text=new ColorUIResource(Color.decode("#0F172A"));
            UIManager.put("Panel.background",page); UIManager.put("Label.foreground",text);
            UIManager.put("Button.font",semibold); UIManager.put("Button.background",primary); UIManager.put("Button.foreground",card);
            UIManager.put("Button.margin",new Insets(10,18,10,18)); UIManager.put("Button.border",new RoundedBorder(Color.decode("#2563EB"),10));
            UIManager.put("TextField.background",card); UIManager.put("PasswordField.background",card); UIManager.put("ComboBox.background",card);
            UIManager.put("TextField.border",new RoundedBorder(Color.decode("#CBD5E1"),10)); UIManager.put("PasswordField.border",new RoundedBorder(Color.decode("#CBD5E1"),10));
            UIManager.put("TextField.margin",new Insets(8,12,8,12)); UIManager.put("PasswordField.margin",new Insets(8,12,8,12));
            UIManager.put("Table.background",card); UIManager.put("Table.alternateRowColor",new ColorUIResource(Color.decode("#F8FAFC"))); UIManager.put("Table.rowHeight",42);
            UIManager.put("Table.selectionBackground",new ColorUIResource(Color.decode("#DBEAFE"))); UIManager.put("Table.selectionForeground",text);
            UIManager.put("Table.gridColor",new ColorUIResource(Color.decode("#E2E8F0"))); UIManager.put("TableHeader.background",navy); UIManager.put("TableHeader.foreground",card); UIManager.put("TableHeader.font",semibold);
            UIManager.put("ScrollPane.border",new RoundedBorder(Color.decode("#E2E8F0"),12)); UIManager.put("ProgressBar.foreground",primary); UIManager.put("ProgressBar.background",new ColorUIResource(Color.decode("#E2E8F0")));
        } catch (Exception ex) { System.err.println("Unable to apply application theme: " + ex.getMessage()); }
    }
    private static final class RoundedBorder extends AbstractBorder {
        private final Color color; private final int radius;
        RoundedBorder(Color color,int radius){this.color=color;this.radius=radius;}
        public Insets getBorderInsets(Component c){return new Insets(2,10,2,10);}
        public void paintBorder(Component c,Graphics g,int x,int y,int w,int h){Graphics2D g2=(Graphics2D)g.create();g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);g2.setColor(color);g2.drawRoundRect(x,y,w-1,h-1,radius,radius);g2.dispose();}
    }
}
