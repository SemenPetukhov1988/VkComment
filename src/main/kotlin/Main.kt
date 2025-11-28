package ru.netology

class PostNotFoundException(message: String) : RuntimeException(message)
data class Post(
    // уникальный идентификатор
    val idPost: Int? = null,
    // текст поста
    val postText: String? = null,
    val comments: MutableList<Comments> = mutableListOf()
) {
    override fun toString(): String {
        return "Идентификатор : ${idPost}, $postText, $comments"
    }
}

data class Comments(
    val idComment: Int? = null,
    val commentText: String? = null,
) {
    override fun toString(): String {
        return "Комментрарий: $commentText "
    }
}

object WallService {
    // создаем массив с постами
    val posts = mutableListOf<Post>()

    // добавление поста в массив
    fun postAdd(post: Post) {
        posts.add(post)
    }

    fun createComments(postId: Int, comments: Comments): Comments {
        for (post in WallService.posts) {
            if (post.idPost == postId) {
                post.comments.add(comments)
                return comments
            }
        }
        throw PostNotFoundException("Пост с id=$postId не найден.")

    }
}


fun main() {
    val post = Post(1, "Первый пост")
    WallService.postAdd(post)
    val post2 = Post(2, "Второй пост ")
    WallService.postAdd(post2)
    try {
        WallService.createComments(1, comments = Comments(1, "Первый комментарий"))
        WallService.createComments(1, comments = Comments(2, "Второй комментарий "))
    } catch (e: PostNotFoundException) {
        println("Ошибка: ${e.message}")
    }
    println(post)


}