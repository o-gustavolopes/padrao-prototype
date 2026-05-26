package com.example.prototype;

import static com.example.prototype.TestRunner.assertEquals;
import static com.example.prototype.TestRunner.assertFalse;
import static com.example.prototype.TestRunner.assertNotSame;
import static com.example.prototype.TestRunner.assertSame;
import static com.example.prototype.TestRunner.assertThrows;
import static com.example.prototype.TestRunner.assertTrue;

import java.util.Arrays;
import java.util.List;

public class PrototypeTests {

    private Employee newOriginal() {
        Address addr = new Address("Rua A", "Juiz de Fora", "Brasil");
        return new Employee("Alice", "Dev", 8000, addr, Arrays.asList("Java", "Git"));
    }

    public void testDeepCloneEqualsButNotSame() {
        Employee original = newOriginal();
        Employee clone = original.cloneDeep();
        assertEquals(original, clone, "Clone deve ser igual ao original");
        assertNotSame(original, clone, "Clone deve ser outra instância");
    }

    public void testDeepCloneAddressIsCopy() {
        Employee original = newOriginal();
        Employee clone = original.cloneDeep();
        assertNotSame(original.getAddress(), clone.getAddress(),
                "Address deveria ser copiado, não compartilhado");
        assertEquals(original.getAddress(), clone.getAddress(),
                "Mas seu conteúdo deve ser igual");
    }

    public void testDeepCloneAddressMutationIsIsolated() {
        Employee original = newOriginal();
        Employee clone = original.cloneDeep();
        clone.getAddress().setCity("Belo Horizonte");
        assertEquals("Juiz de Fora", original.getAddress().getCity(),
                "Original deve continuar com sua cidade");
        assertEquals("Belo Horizonte", clone.getAddress().getCity(), "Clone mudou");
    }

    public void testDeepCloneSkillsListIsCopy() {
        Employee original = newOriginal();
        Employee clone = original.cloneDeep();
        clone.addSkill("Kotlin");
        assertFalse(original.getSkills().contains("Kotlin"),
                "Original NÃO deve receber a nova skill");
        assertTrue(clone.getSkills().contains("Kotlin"),
                "Clone deve ter a nova skill");
    }

    public void testDeepClonePrimitiveMutationIsIsolated() {
        Employee original = newOriginal();
        Employee clone = original.cloneDeep();
        clone.setName("Bob");
        clone.setSalary(20000);
        assertEquals("Alice", original.getName(), "Nome do original preservado");
        assertEquals(8000, original.getSalary(), "Salário do original preservado");
        assertEquals("Bob", clone.getName(), "Nome do clone");
        assertEquals(20000, clone.getSalary(), "Salário do clone");
    }

    public void testShallowCloneSharesAddressReference() {
        Employee original = newOriginal();
        Employee shallow = original.cloneShallow();
        assertSame(original.getAddress(), shallow.getAddress(),
                "Address é a MESMA instância (clone raso)");
        shallow.getAddress().setCity("CIDADE-MODIFICADA");
        assertEquals("CIDADE-MODIFICADA", original.getAddress().getCity(),
                "Original também muda (consequência do compartilhamento)");
    }

    public void testRegistryReturnsIndependentClones() {
        PrototypeRegistry<Employee> reg = new PrototypeRegistry<>();
        reg.register("dev", newOriginal());

        Employee a = reg.get("dev");
        Employee b = reg.get("dev");

        assertNotSame(a, b, "Cada get devolve cópia independente");

        a.setName("Aline");
        a.addSkill("Docker");

        assertEquals("Alice", b.getName(), "B não muda quando A muda");
        assertFalse(b.getSkills().contains("Docker"), "B não recebeu skill nova de A");

        Employee proto = reg.get("dev");
        assertEquals("Alice", proto.getName(), "Protótipo registrado segue intacto");
        assertFalse(proto.getSkills().contains("Docker"), "Protótipo sem skill nova");
    }

    public void testRegistryUnknownKeyThrows() {
        PrototypeRegistry<Employee> reg = new PrototypeRegistry<>();
        assertThrows(IllegalArgumentException.class,
                () -> reg.get("nao-existe"),
                "Chave inexistente deve lançar IllegalArgumentException");
    }

    public void testRegistryContainsAndUnregister() {
        PrototypeRegistry<Employee> reg = new PrototypeRegistry<>();
        reg.register("x", newOriginal());
        assertTrue(reg.contains("x"), "Deve conter x");
        assertEquals(1, reg.size(), "Tamanho 1");
        assertTrue(reg.unregister("x"), "Unregister retorna true");
        assertFalse(reg.contains("x"), "Não deve mais conter x");
        assertFalse(reg.unregister("x"), "Unregister duplo retorna false");
    }

    public void testGetSkillsIsUnmodifiable() {
        Employee e = newOriginal();
        List<String> skills = e.getSkills();
        assertThrows(UnsupportedOperationException.class,
                () -> skills.add("hack"),
                "Lista de skills deve ser imutável");
    }

    public void testConstructorMakesDefensiveCopyOfSkills() {
        java.util.List<String> input = new java.util.ArrayList<>();
        input.add("Java");
        Employee e = new Employee("X", "Y", 1, new Address("a","b","c"), input);
        input.add("Python"); // muda lista original
        assertFalse(e.getSkills().contains("Python"),
                "Modificar a lista original NÃO deve afetar o Employee");
    }

    public static void main(String[] args) {
        int code = TestRunner.run(PrototypeTests.class);
        System.exit(code);
    }
}
