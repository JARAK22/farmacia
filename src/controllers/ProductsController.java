package controllers;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import models.DynamicComboBox;
import static models.EmployeesDAO.rol_user;
import models.Products;
import models.ProductsDAO;
import views.SystemView;

public class ProductsController implements ActionListener, MouseListener, KeyListener {

    private Products products;
    private ProductsDAO products_dao;
    private SystemView views;
    String rol = rol_user;
    DefaultTableModel model = new DefaultTableModel();

    public ProductsController(Products products, ProductsDAO products_dao, SystemView views) {
        this.products = products;
        this.products_dao = products_dao;
        this.views = views;
        // Boton para registrar producto
        this.views.btn_register_product.addActionListener(this);
        // Boton para modificar producto
        this.views.btn_update_product.addActionListener(this);
        // Boton para eliminar producto
        this.views.btn_delete_product.addActionListener(this);
        // Boton para cancelar
        this.views.btn_cancel_product.addActionListener(this);
        // Buscador
        this.views.txt_search_product.addKeyListener(this);
        this.views.jLabelProducts.addMouseListener(this);
        this.views.products_table.addMouseListener(this);
    }

    /**
     *
     * @param e
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == views.btn_register_product) {
            // Verificacion si los campos estan vacios
            if (views.txt_product_code.getText().equals("")
                    || views.txt_product_name.getText().equals("")
                    || views.txt_product_description.getText().equals("")
                    || views.txt_product_price.getText().equals("")
                    || views.cmb_product_category.getSelectedItem().toString().equals("")) {
                JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios");
            } else {
                products.setCode(Integer.parseInt(views.txt_product_code.getText()));
                products.setName(views.txt_product_name.getText().trim());
                products.setDescription(views.txt_product_description.getText().trim());
                products.setUnit_price(Double.parseDouble(views.txt_product_price.getText()));
                DynamicComboBox category_id = (DynamicComboBox) views.cmb_product_category.getSelectedItem();
                products.setCategory_id(category_id.getId());

                if (products_dao.registerProductQuery(products)) {
                    cleanTable();
                    cleanFields();
                    listAllProducts();
                    JOptionPane.showMessageDialog(null, "Producto registrado con éxito");
                } else {
                    JOptionPane.showMessageDialog(null, "На ocurrido un error al registrar al producto");
                }
            }
        }else if (e.getSource() == views.btn_update_product){
            if (views.txt_product_code.getText().equals("")
                    || views.txt_product_name.getText().equals("")
                    || views.txt_product_description.getText().equals("")
                    || views.txt_product_price.getText().equals("")
                    || views.cmb_product_category.getSelectedItem().toString().equals("")) {
                JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios");
            }else{
                products.setCode(Integer.parseInt(views.txt_product_code.getText()));
                products.setName(views.txt_product_name.getText().trim());
                products.setDescription(views.txt_product_description.getText().trim());
                products.setUnit_price(Double.parseDouble(views.txt_product_price.getText()));
                // Optener el id de la categoria
                DynamicComboBox category_id = (DynamicComboBox) views.cmb_product_category.getSelectedItem();
                products.setCategory_id(category_id.getId());
                // Pasar id al metodo
                products.setId(Integer.parseInt(views.txt_product_id.getText()));
                if (products_dao.updateProductQuery(products)){
                    cleanTable();
                    cleanFields();
                    listAllProducts();
                    JOptionPane.showMessageDialog(null, "Producto modificado con éxito");
                }else{
                    JOptionPane.showMessageDialog(null, "Ocurrio un error al modificar el producto");
                }
            }
        }else if (e.getSource() == views.btn_delete_product) {
            // eliminar cliente
            int row = views.products_table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(null, "Debes seleccionar un producto para eliminar");
            } else {
                int id = Integer.parseInt(views.products_table.getValueAt(row, 0).toString());
                int question = JOptionPane.showConfirmDialog(null, "Seguro que quiere eliminar este producto");

                if (question == 0 && products_dao.deleteProductQuery(id) != false) {
                    cleanFields();
                    views.btn_register_product.setEnabled(true);
                    cleanTable();
                    listAllProducts();
                    JOptionPane.showMessageDialog(null, "Producto eliminado con exito");
                }
            }
        } else if (e.getSource() == views.btn_cancel_product) {
            // Boton para cancelar 
            cleanFields();
            views.btn_register_product.setEnabled(true);
        }
    }

    // Listar todos los empleados
    public void listAllProducts() {
        if (rol.equals("Administrador") || rol.equals("Auxiliar")) {
            List<Products> list = products_dao.listProductQuery(views.txt_search_product.getText());
            model = (DefaultTableModel) views.products_table.getModel();
            Object[] row = new Object[7];
            for (int i = 0; i < list.size(); i++) {
                row[0] = list.get(i).getId();
                row[1] = list.get(i).getCode();
                row[2] = list.get(i).getName();
                row[3] = list.get(i).getDescription();
                row[4] = list.get(i).getUnit_price();
                row[5] = list.get(i).getProduct_quantity();
                row[6] = list.get(i).getCategory_name();
                model.addRow(row);
            }
            views.products_table.setModel(model);

            if (rol.equals("Auxiliar")) {
                views.btn_register_product.setEnabled(false);
                views.btn_update_product.setEnabled(false);
                views.btn_delete_product.setEnabled(false);
                views.btn_cancel_product.setEnabled(false);
                views.txt_product_code.setEnabled(false);
                views.txt_product_description.setEnabled(false);
                views.txt_product_id.setEditable(false);
                views.txt_product_name.setEditable(false);
                views.txt_product_price.setEditable(false);
            }
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // al precionar en una fila
        if (e.getSource() == views.products_table) {
            int row = views.products_table.rowAtPoint(e.getPoint());
            views.txt_product_id.setText(views.products_table.getValueAt(row, 0).toString());
            products = products_dao.searchProduct(Integer.parseInt(views.txt_product_id.getText()));
            views.txt_product_code.setText("" + products.getCode());
            views.txt_product_name.setText(products.getName());
            views.txt_product_description.setText(products.getDescription());
            views.txt_product_price.setText("" + products.getUnit_price());
            views.cmb_product_category.setSelectedItem(new DynamicComboBox(products.getCategory_id(), products.getCategory_name()));
            //Deshabilitar
            views.btn_register_product.setEnabled(false);
        }else if (e.getSource() == views.jLabelProducts) {
            views.jTabbedPane1.setSelectedIndex(0);
            //Limpiar tabla
            cleanTable();
            //Limpiar campos
            cleanFields();
            //Listar producto
            listAllProducts();
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getSource() == views.txt_search_product) {
            cleanTable();
            listAllProducts();
        }
    }

    public void cleanTable() {
        for (int i = 0; i < model.getRowCount(); i++) {
            model.removeRow(i);
            i = i - 1;
        }
    }

    public void cleanFields() {
        views.txt_product_id.setText("");
        views.txt_product_code.setText("");
        views.txt_product_name.setText("");
        views.txt_product_description.setText("");
        views.txt_product_price.setText("");
    }
}
