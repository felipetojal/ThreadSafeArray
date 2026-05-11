import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ThreadSafeArray {
    private int[]array;
    // Lock usado pois é necessário garantir que, mesmo na leitura (buscar)
    // não haja race condition na variável.
    private ReentrantReadWriteLock lock;
    private int tamanho;

    public ThreadSafeArray(int tamanho) {
        this.lock = new ReentrantReadWriteLock();
        this.tamanho = tamanho;
        this.array = new int[tamanho];
    }

    public void adicionar(int index, int valor) {
        // Trava de escrita.
        lock.writeLock().lock();
        try {
            array[index] = valor;
        } finally {
            lock.writeLock().unlock();
        }
    }

    public void deletar(int chave) {
        // Trava de escrita.
        lock.writeLock().lock();
        try {
            array[chave] = 0;
        } finally {
            lock.writeLock().unlock();
        }
    }

    public int buscar(int chave) {
        // Trava de leitura.
        lock.readLock().lock();
        try {
            return array[chave];
        } finally {
            lock.readLock().unlock();
        }
    }
}