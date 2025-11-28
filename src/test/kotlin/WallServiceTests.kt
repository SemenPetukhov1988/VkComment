import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.ExpectedException
import ru.netology.Comments
import ru.netology.Post
import ru.netology.PostNotFoundException
import ru.netology.WallService

class WallServiceTests {
    @Test
    fun shouldAddCommentSuccessfully() {
        // Arrange (подготовка)
        val wallService = WallService
        val existingPost = Post(idPost = 1, postText = "Основной пост")
        wallService.postAdd(existingPost)
        val comment = Comments(idComment = 1, commentText = "Новый комментарий")

        // Act (действие)
        val addedComment = wallService.createComments(1, comment)
        // Assert (проверка)
        assertEquals(comment, addedComment) // Проверяем, что вернули тот же объект
        assertEquals(1, existingPost.comments.size) // Проверяем, что добавился один комментарий
        assertEquals(comment.commentText, existingPost.comments[0].commentText)
    }
    @get:Rule
    val thrown = ExpectedException.none() // Регистрация правила ожидания исключения

    @Test
    fun shouldThrowWhenAddingCommentToNonexistentPost() {
        // Arrange (подготовка)
        val wallService = WallService
        val nonExistentPostId = 999
        val comment = Comments(idComment = 1, commentText = "Комментарий к несуществующему посту")

        // Expectation (ожидаем исключение)
        thrown.expect(PostNotFoundException::class.java) // Ждём появление PostNotFoundException
        thrown.expectMessage("Пост с id=$nonExistentPostId не найден.")

        // Act (действие)
        wallService.createComments(nonExistentPostId, comment)
    }
}

