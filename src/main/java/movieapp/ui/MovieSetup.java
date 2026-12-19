/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package movieapp.ui;

import java.util.ArrayList;
import java.util.HashMap;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import movieapp.dao.model.Actor;
import movieapp.dao.model.Genre;
import movieapp.dao.model.Movie;
import movieapp.service.ActorService;
import movieapp.service.App;
import movieapp.service.GenreService;
import movieapp.service.MovieService;

/**
 *
 * @author MSI
 */
public class MovieSetup extends javax.swing.JFrame implements TableModelListener,ListSelectionListener {
     App app = App.getSingleton();
    MovieService movieService = app.getMovieService();
    GenreService genreService = app.getGenreService();
    ActorService actorService = app.getActorService();
    HashMap<String,Integer> genreAndId = new HashMap<String,Integer>();
    HashMap<String,Integer> actorAndId = new HashMap<String,Integer>();
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MovieSetup.class.getName());
      public MovieSetup() {
        initComponents();
        this.loadMovies();
        this.loadGenresToComboBox();
        this.tblMovie.getModel().addTableModelListener(this);
        this.tblMovie.getSelectionModel().addListSelectionListener(this);
        this.loadActorsToComboBox();
    }
    /**
     * Creates new form MovieSetup
     */
     String getGenreFromMovie(int movieId){
      ArrayList<Genre> genres = this.genreService.getAllGenreByMovieId(movieId);
      String str="";
      for(Genre genre : genres){
          if(str.length()>0){
              str+=","+genre.name();
          }
          else{
              str = genre.name();
          }
      }
      return str;
  }
    void addMovie(){
        String title =this.txtTitle.getText();
        int year = Integer.parseInt(this.txtYear.getText());
        this.movieService.addMovie(title, year);
        this.loadMovies();
    }
    void clear(){
        this.txtTitle.setText("");
        this.txtYear.setText("");
    }
     void loadMovies()
    {
        ArrayList<Movie> movies = this.movieService.getAllMovie();
        DefaultTableModel model = (DefaultTableModel) this.tblMovie.getModel();
        model.setRowCount(0);
        for(Movie movie : movies){
            Object[] row = new Object[4];
            row[0]=movie.id();
            row[1] = movie.title();
            row[2] = movie.year();
            row[3] = getGenreFromMovie(movie.id());
            model.addRow(row);
        }
        
    }
  private void deleteMovie() {
    int row = this.tblMovie.getSelectedRow();

    if (row != -1) {
        int result = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete?",
            "Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (result == JOptionPane.YES_OPTION) {
            int id = (Integer) this.tblMovie.getValueAt(row, 0);

            this.movieService.deleteMovieById(id);
            this.loadMovies();
        }
    }
}
  void addGenreToMovie()
  {
      int row = this.tblMovie.getSelectedRow();
      if(row!=-1)
      {
          Integer movieId = (Integer) this.tblMovie.getModel().getValueAt(row,0);
          String genre = (String)this.cboGenres.getSelectedItem();
          Integer genreId = this.genreAndId.get(genre);
          this.movieService.addGenreToMovie(movieId,genreId);
          this.loadMovies();
      }
  }
  void loadGenresToComboBox(){
      ArrayList<Genre> genres =this.genreService.getAllGenre();
      for(Genre genre: genres){
          this.cboGenres.addItem(genre.name());
          this.genreAndId.put(genre.name(), genre.id());
      }
  }
    void loadActorsToComboBox()
    {
         ArrayList<Actor> actors =this.actorService.getAllActors();
      for(Actor actor: actors){
          this.cmbActor.addItem(actor.name());
          this.actorAndId.put(actor.name(), actor.id());
      }
    }
   void loadActorForMovie(int movieId) {
       ArrayList<Actor> actors = (ArrayList)this.movieService.getAllActorByMovieId(movieId);
       this.loadActorListBox(actors);
   }
   void loadActorListBox(ArrayList<Actor> actors){
       
       DefaultListModel<String> listModel = new DefaultListModel();
       for(Actor actor: actors)
       {
           listModel.addElement(actor.name());
           this.actorAndId.put(actor.name(), actor.id());
       }
       this.lstActorInMovie.setModel(listModel);
   }
   
 private void addActorToMovie() {

    int row = this.tblMovie.getSelectedRow();

    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Please select a movie");
        return;
    }

    Integer movieId = (Integer) this.tblMovie.getValueAt(row, 0);

    String actor = (String) this.cmbActor.getSelectedItem();

    Integer actorId = this.actorAndId.get(actor);

    if (actorId == null) {
        JOptionPane.showMessageDialog(this, "Please select an actor");
        return;
    }

    this.movieService.addActorToMovie(movieId, actorId);

    this.loadActorForMovie(movieId);
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtTitle = new javax.swing.JTextField();
        txtYear = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblMovie = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        cboGenres = new javax.swing.JComboBox<>();
        btnAddGenre = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        cmbActor = new javax.swing.JComboBox<>();
        btnAddActor = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        lstActorInMovie = new javax.swing.JList<>();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("title");

        jLabel2.setText("year");

        btnAdd.setText("add");
        btnAdd.addActionListener(this::btnAddActionPerformed);

        btnDelete.setText("delete");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);

        tblMovie.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "id", "title", "year", "gneres"
            }
        ));
        jScrollPane1.setViewportView(tblMovie);

        jLabel3.setText("genre");

        cboGenres.addActionListener(this::cboGenresActionPerformed);

        btnAddGenre.setText("add genre");
        btnAddGenre.addActionListener(this::btnAddGenreActionPerformed);

        btnAddActor.setText("add actor");
        btnAddActor.addActionListener(this::btnAddActorActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(21, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnAddActor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cmbActor, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(13, 13, 13))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addComponent(btnAddActor)
                .addGap(18, 18, 18)
                .addComponent(cmbActor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(47, Short.MAX_VALUE))
        );

        jScrollPane2.setViewportView(lstActorInMovie);

        jLabel4.setText("actor in movie");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel2))
                                .addGap(28, 28, 28)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnAdd)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(btnDelete))
                                    .addComponent(txtYear)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(cboGenres, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnAddGenre))
                                    .addComponent(txtTitle))))
                        .addGap(18, 18, 18)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 146, Short.MAX_VALUE)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))))
                .addContainerGap(238, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(txtTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(25, 25, 25)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtYear, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel3)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(cboGenres, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnAddGenre)))
                        .addGap(23, 23, 23)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAdd)
                            .addComponent(btnDelete)))
                    .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 321, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 271, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(47, 47, 47))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        // TODO add your handling code here:
        this.addMovie();
        this.clear();
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
            // TODO add your handling code here:
            this.deleteMovie();
            this.loadMovies();
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void cboGenresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboGenresActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboGenresActionPerformed

    private void btnAddGenreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddGenreActionPerformed
        // TODO add your handling code here:
       this.addGenreToMovie();
    }//GEN-LAST:event_btnAddGenreActionPerformed

    private void btnAddActorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActorActionPerformed
        // TODO add your handling code here:
        this.addActorToMovie();
    }//GEN-LAST:event_btnAddActorActionPerformed
    @Override
    public void tableChanged(TableModelEvent e){
        int row = e.getFirstRow();
        int column = e.getColumn();
        if(e.getType()==TableModelEvent.UPDATE){
            TableModel model = (TableModel) e.getSource();
            Integer id = (Integer)model.getValueAt(row,0);
            String title = (String)model.getValueAt(row, 1);
            Integer year =(Integer)model.getValueAt(row,2);
            Movie updateMove = new Movie(id,title,year);
            this.movieService.updateMovie(updateMove);
        }
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new MovieSetup().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnAddActor;
    private javax.swing.JButton btnAddGenre;
    private javax.swing.JButton btnDelete;
    private javax.swing.JComboBox<String> cboGenres;
    private javax.swing.JComboBox<String> cmbActor;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JList<String> lstActorInMovie;
    private javax.swing.JTable tblMovie;
    private javax.swing.JTextField txtTitle;
    private javax.swing.JTextField txtYear;
    // End of variables declaration//GEN-END:variables

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if(!e.getValueIsAdjusting()){
            int selectedRow = this.tblMovie.getSelectedRow();
            if(selectedRow!=-1){
                System.out.println("Selection changed.Selected row: "+selectedRow);
                
                Integer movieId =(Integer) this.tblMovie.getModel().getValueAt(selectedRow, 0);
                System.out.println("value in first column : "+movieId);
                this.loadActorForMovie(movieId);
            }
        }
    }
}
