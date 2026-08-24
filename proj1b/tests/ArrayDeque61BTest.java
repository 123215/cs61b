import jh61b.utils.Reflection;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.List;

import static com.google.common.truth.Truth.assertThat;
import static com.google.common.truth.Truth.assertWithMessage;

public class ArrayDeque61BTest {

//     @Test
//     @DisplayName("ArrayDeque61B has no fields besides backing array and primitives")
//     void noNonTrivialFields() {
//         List<Field> badFields = Reflection.getFields(ArrayDeque61B.class)
//                 .filter(f -> !(f.getType().isPrimitive() || f.getType().equals(Object[].class) || f.isSynthetic()))
//                 .toList();
//
//         assertWithMessage("Found fields that are not array or primitives").that(badFields).isEmpty();
//     }

        @Test
        public void addfirst(){
            Deque61B<Integer> a=new ArrayDeque61B<>();
            a.addFirst(0);
            a.addFirst(1);
            a.addFirst(2);
            a.addLast(8);
            a.addLast(9);
            a.addLast(10);
            a.addFirst(3);
            a.addLast(11);
            a.addFirst(4);
            a.removeLast();
            a.removeFirst();
            assertThat(a.toList()).containsExactly(3,2,1,0,8,9,10).inOrder();
            assertThat(a.size()).isEqualTo(7);
        }

}
