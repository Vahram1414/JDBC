import model.Post;
import view.LabelView;
import view.PostView;

import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {
        LabelView labelView = new LabelView();
//        labelView.createLabel();
//        labelView.getAll();
        PostView postView = new PostView();
//        postView.createPost();
//        postView.getById();
//        postView.getAll();
        postView.createPost();
//        postView.updatePost();
//        postView.deleteByIdPost();
    }
}
