package fr._42.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

class HtmlAnnotationsTest {

    @Test
    void htmlFormDeclaresSourceRetentionAndTypeTarget() throws NoSuchMethodException {
        Retention retention = HtmlForm.class.getAnnotation(Retention.class);
        Target target = HtmlForm.class.getAnnotation(Target.class);

        assertNotNull(retention);
        assertEquals(RetentionPolicy.SOURCE, retention.value());
        assertNotNull(target);
        assertArrayEquals(new ElementType[]{ElementType.TYPE}, target.value());
        assertEquals("get", HtmlForm.class.getMethod("method").getDefaultValue());
    }

    @Test
    void htmlInputDeclaresSourceRetentionAndFieldTarget() throws NoSuchMethodException {
        Retention retention = HtmlInput.class.getAnnotation(Retention.class);
        Target target = HtmlInput.class.getAnnotation(Target.class);

        assertNotNull(retention);
        assertEquals(RetentionPolicy.SOURCE, retention.value());
        assertNotNull(target);
        assertArrayEquals(new ElementType[]{ElementType.FIELD}, target.value());
        assertEquals("", HtmlInput.class.getMethod("placeholder").getDefaultValue());
    }
}
