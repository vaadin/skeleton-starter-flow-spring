package org.vaadin.example;

import com.vaadin.browserless.SpringBrowserlessTest;
import com.vaadin.flow.component.Key;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.textfield.TextField;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class MainViewTest extends SpringBrowserlessTest {

    @BeforeEach
    public void open() {
        navigate(MainView.class);
    }

    @Test
    public void clickingButtonShowsGreeting() {
        Assertions.assertTrue(find(Paragraph.class).all().isEmpty());
        test(find(Button.class).single()).click();
        Assertions.assertFalse(find(Paragraph.class).all().isEmpty());
    }

    @Test
    public void clickingButtonTwiceShowsTwoGreetings() {
        Assertions.assertTrue(find(Paragraph.class).all().isEmpty());
        Button button = find(Button.class).single();
        test(button).click();
        test(button).click();
        Assertions.assertEquals(2, find(Paragraph.class).all().size());
    }

    @Test
    public void testClickButtonShowsHelloAnonymousUserGreetingWhenUserNameIsEmpty() {
        test(find(Button.class).single()).click();
        Paragraph msg = find(Paragraph.class).single();
        Assertions.assertEquals("Hello anonymous user", msg.getText());
    }

    @Test
    public void testClickButtonShowsHelloUserGreetingWhenUserIsNotEmpty() {
        test(find(TextField.class).single()).setValue("Vaadiner");
        test(find(Button.class).single()).click();
        Paragraph msg = find(Paragraph.class).single();
        Assertions.assertEquals("Hello Vaadiner", msg.getText());
    }

    @Test
    public void testEnterShowsHelloUserGreetingWhenUserIsNotEmpty() {
        test(find(TextField.class).single()).setValue("Vaadiner");
        fireShortcut(Key.ENTER);
        Paragraph msg = find(Paragraph.class).single();
        Assertions.assertEquals("Hello Vaadiner", msg.getText());
    }
}
