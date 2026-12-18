package io.avaje.metrics.agent.asm;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class AsmVersionTest {

  @Test
  public void readsJava28ClassFile() {
    ClassWriter writer = new ClassWriter(0);
    writer.visit(Opcodes.V28, Opcodes.ACC_PUBLIC, "test/Java28", null, "java/lang/Object", null);
    writer.visitEnd();

    int[] visitedVersion = {-1};
    ClassVisitor visitor =
        new ClassVisitor(Opcodes.ASM9) {
          @Override
          public void visit(
              int version,
              int access,
              String name,
              String signature,
              String superName,
              String[] interfaces) {
            visitedVersion[0] = version;
          }
        };

    new ClassReader(writer.toByteArray()).accept(visitor, 0);

    assertEquals(Opcodes.V28, visitedVersion[0]);
  }
}
