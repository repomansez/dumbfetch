import java.io.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

class StringArrayListIterator implements Iterable<String> {
    ArrayList<String> internalStringArrayList;

    public StringArrayListIterator(String[] stringListForInternalStringArrayList) {
        this.internalStringArrayList = new ArrayList<String>();
        for (String stringToBeAddedToInternalStringArrayList : stringListForInternalStringArrayList) {
            this.internalStringArrayList.add(stringToBeAddedToInternalStringArrayList);
        }
    }

    public void addNewStringToInternalStringArrayList(String stringToBeAddedToInternalStringArrayList) {
        this.internalStringArrayList.add(stringToBeAddedToInternalStringArrayList);
    }

    public void clearInternalStringArrayList() {
        this.internalStringArrayList.clear();
    }

    @Override
    public Iterator<String> iterator() {
        return new Iterator<>() {
            private int currentIndexWithinStringArray = 0;

            @Override
            public boolean hasNext() {
                return this.currentIndexWithinStringArray < internalStringArrayList.size();
            }

            @Override
            public String next() {
                if (!this.hasNext()) {
                    throw new NoSuchElementException();
                }
                String stringToBeReturned = internalStringArrayList.get(currentIndexWithinStringArray);
                currentIndexWithinStringArray++;
                return stringToBeReturned;
            }
        };
    }
}

class MessageArrayListHandler {
    StringArrayListIterator internalMessageArrayListIterator;

    public MessageArrayListHandler() {
        String[] stringArrayToBeAddedToInternalMessageArrayListIterator = new String[]{};
        this.internalMessageArrayListIterator = new StringArrayListIterator(stringArrayToBeAddedToInternalMessageArrayListIterator);
    }

    public void addNewMessageToInternalMessageArrayList(String messageToBeAddedToInternalMessageArrayList) {
        this.internalMessageArrayListIterator.addNewStringToInternalStringArrayList(messageToBeAddedToInternalMessageArrayList);
    }

    public StringArrayListIterator getInternalMessageArrayList() {
        return this.internalMessageArrayListIterator;
    }

    public void setInternalMessageArrayList(StringArrayListIterator messageArrayListToBeAddedToInternalMessageArrayList) {
        // This loop is actually more efficient than simply setting the `internalMessageArrayList` because I thought
        // it would be funnier to write the code like this.
        for (String messageToBeAddedToInternalMessageArrayList : messageArrayListToBeAddedToInternalMessageArrayList) {
            this.addNewMessageToInternalMessageArrayList(messageToBeAddedToInternalMessageArrayList);
        }
    }

    public void clearInternalMessageArrayList() {
        this.internalMessageArrayListIterator.clearInternalStringArrayList();
    }
}

class MessageArrayListPrinter {
    MessageArrayListHandler internalMessageArrayListHandler;

    public MessageArrayListPrinter(StringArrayListIterator stringArrayListIteratorForInternalMessageArrayListHandler) {
        this.internalMessageArrayListHandler = new MessageArrayListHandler();
        this.internalMessageArrayListHandler.setInternalMessageArrayList(stringArrayListIteratorForInternalMessageArrayListHandler);
    }

    public void printIndividualMessageString(String stringToBePrintedOut) {
        System.out.print(stringToBePrintedOut);
    }

    public void printAllMessagesFromInternalMessageArrayListHandler() {
        StringArrayListIterator messageArrayListToBePrintedOut = this.internalMessageArrayListHandler.getInternalMessageArrayList();
        for (String messageToBePrintedOut : messageArrayListToBePrintedOut) {
            this.printIndividualMessageString(messageToBePrintedOut);
        }
        this.internalMessageArrayListHandler.clearInternalMessageArrayList();
    }

    public void printAllMessagesFromInternalMessageArrayListHandlerPlusNewline() {
        this.printAllMessagesFromInternalMessageArrayListHandler();
        this.printIndividualMessageString("\n");
    }
}

public class fetch {
    public static void main(String[] args) {
        StringArrayListIterator messageListForTheMessageArrayListPrinter = new StringArrayListIterator(new String[]{"piss"});
        MessageArrayListPrinter messageArrayListPrinterThatPrintsTheMessageList = new MessageArrayListPrinter(messageListForTheMessageArrayListPrinter);
        messageArrayListPrinterThatPrintsTheMessageList.printAllMessagesFromInternalMessageArrayListHandlerPlusNewline();
    }
}
