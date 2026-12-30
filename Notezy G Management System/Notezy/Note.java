
import java.io.Serializable;
public class Note implements Serializable {
    int noteId;
    String title;
    String description;
    String category;
    public Note() {
  }
    public Note(int id,String title,String description,String category){
        this.noteId=id;
        this.title=title;
        this.description=description;
        this.category=category;
  }
    public String toString() {
        return noteId+" "+title+" "+description+" "+category;
    }
}
