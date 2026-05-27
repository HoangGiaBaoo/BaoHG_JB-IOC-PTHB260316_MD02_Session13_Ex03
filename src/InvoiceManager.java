import java.util.ArrayList;

public class InvoiceManager implements Manage<Invoice> {
    ArrayList<Invoice> list = new ArrayList<>();

    public void add(Invoice item)               { list.add(item); }
    public void update(int index, Invoice item) { list.set(index, item); }
    public void delete(int index)               { list.remove(index); }
    public void display() {
        for (int i = 0; i < list.size(); i++)
            System.out.println((i+1) + ". ID : " + list.get(i).id + " , Mã hóa đơn: " + list.get(i).code + ", Số tiền: " + list.get(i).amount);
    }

    public int findById(int id) {
        for (int i = 0; i < list.size(); i++)
            if (list.get(i).id == id) return i;
        return -1;
    }
}
