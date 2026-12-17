package view;

import controller.LabelController;
import controller.PostController;
import model.Label;
import model.Post;
import repository.PostRepository;

import java.sql.SQLException;
import java.util.*;

public class PostView {
    private final PostController controller = new PostController();
    private final LabelController labelController = new LabelController();
    private final Scanner scanner = new Scanner(System.in);

    public void createPost() throws SQLException {
            List<Label> availableLabels = new ArrayList<>(labelController.getAll());

            while (true) {
                System.out.println("\nДоступные labels:");
                if (availableLabels.isEmpty()) {
                    System.out.println("Свободных labels больше нет.");
                } else {
                    for (Label label : availableLabels) {
                        System.out.println(label.getId() + " — " + label.getName());
                    }
                }

                System.out.println(
                        "Введите ID labels через запятую или нажмите Enter, чтобы создать пост без меток:"
                );
                String input = scanner.nextLine().trim();

                List<Label> selectedLabels = new ArrayList<>();
                List<Integer> selectedIds = new ArrayList<>();

                if (!input.isEmpty()) {
                    String[] ids = input.split(",");

                    for (String value : ids) {
                        try {
                            int id = Integer.parseInt(value.trim());

                            Label selectedLabel = null;
                            for (Label label : availableLabels) {
                                if (label.getId() == id) {
                                    selectedLabel = label;
                                    break;
                                }
                            }

                            if (selectedLabel == null) {
                                System.out.println("Label с ID " + id + " недоступен — пропускаю.");
                            } else if (!selectedIds.contains(id)) {
                                selectedLabels.add(selectedLabel);
                                selectedIds.add(id);
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Некорректный ID: " + value.trim() + " — пропускаю.");
                        }
                    }
                }

                System.out.print("Введите content поста: ");
                String content = scanner.nextLine();

                System.out.print("Введите created поста: ");
                String created = scanner.nextLine();

                System.out.print("Введите updated поста: ");
                String updated = scanner.nextLine();

                Post post = new Post();
                post.setContent(content);
                post.setCreated(created);
                post.setUpdated(updated);
                post.setLabels(selectedLabels);

                Post savedPost = controller.save(post);

                if (savedPost == null) {
                    System.out.println("Пост не сохранён. Выбранные labels оставлены в списке.");
                } else {
                    System.out.println("Пост сохранён. ID: " + savedPost.getId());
                    System.out.println("К посту добавлено labels: " + selectedLabels.size());

                    availableLabels.removeIf(label -> selectedIds.contains(label.getId()));
                }

                System.out.print("Создать ещё один пост? (да/нет): ");
                String answer = scanner.nextLine().trim();

                if (!answer.equalsIgnoreCase("да")) {
                    break;
                }
            }

//        public void updatePost () {
//            System.out.println("Enter id Post");
//            Integer id = scanner.nextInt();
//            System.out.println("Enter content post");
//            String content = scanner.nextLine();
//            System.out.println("Enter created post");
//            String created = scanner.nextLine();
//            System.out.println("Enter updated post");
//            String updated = scanner.nextLine();
//            Post p = controller.updatePost(id, content, created, updated);
//            System.out.println("You have entered: " + p);
//        }
//
//        public void getAll () throws SQLException {
//            List<Post> p = controller.getAll();
//        }
//
//        public void getById () {
//        }
//
//        public void deleteByIdPost () {
//            System.out.println("Enter id Post");
//            Integer id = scanner.nextInt();
//            System.out.println("Delete post with id: "
//                    + controller.getById(id)
//                    + " and name: " + controller.getById(id));
//        }
//
//
            }
        }
