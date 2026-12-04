package org.addy.util;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class IOUtilTest {
	private static final File file1 = new File("files/image-from-pexels.jpg");
	private static final File file2 = new File("files/image-from-internet.png");
	private static final File file3 = new File("files");
	private static final File file4 = new File("files/dummy-document.pdf");

	@Test
	void checkingFilesWorks() {
		assertTrue(IOUtil.exists(file1.getPath()));
		assertTrue(IOUtil.exists(file2.getPath()));
		assertTrue(IOUtil.isDirectory(file3.getPath()));
		assertTrue(IOUtil.isFile(file4.getPath()));
		assertFalse(IOUtil.isHidden(file4.getPath()));
	}

	@Test
	void pathPartExtractionWorks() {
		assertEquals(file3.getPath(), IOUtil.getDirectory(file1.getPath()));
		assertEquals("image-from-pexels.jpg", IOUtil.getFileName(file1.getPath()));
		assertEquals(".jpg", IOUtil.getExtension(file1.getPath()));
		assertEquals("files" + File.separator + "image-from-pexels.png", IOUtil.changeExtension(file1.getPath(), ".png"));
		assertTrue(IOUtil.getExtension(file3.getPath()).isEmpty());
		assertEquals("files.gif", IOUtil.changeExtension(file3.getPath(), ".gif"));
	}

	@Test
	void getContentTypeWorks() {
		assertEquals("image/jpeg", IOUtil.getContentType(file1.getName()));
		assertEquals("image/png", IOUtil.getContentType(file2.getName()));
		assertEquals("application/pdf", IOUtil.getContentType(file4.getName()));
		assertNull(IOUtil.getContentType(file3.getPath()));
	}

	@Test
	void combineWorks() {
		assertEquals("files" + File.separator + "toto.docx", IOUtil.combine("files", "toto.docx"));
		assertEquals("files" + File.separator + "scripts" + File.separator + "init.sh",
				IOUtil.combine("files", "scripts", "init.sh"));
	}

	@Test
	void gettingSystemDirsWorks() {
		assertTrue(IOUtil.isDirectory(IOUtil.getUserDir()));
		assertTrue(IOUtil.isDirectory(IOUtil.getCurrentDir()));
		assertTrue(IOUtil.isFile(IOUtil.combine(IOUtil.getCurrentDir(), file1.getPath())));
		assertTrue(IOUtil.isDirectory(IOUtil.getTempDir()));
	}

	@Test
	void movingFilesWorks() {
		String source = file1.getPath();
		String dest = IOUtil.combine(IOUtil.getDirectory(source), "target.jpg");
		assertFalse(IOUtil.exists(dest));

		IOUtil.move(source, dest);
		assertTrue(IOUtil.isFile(dest));
		assertFalse(IOUtil.exists(source));

		IOUtil.move(dest, source);
		assertFalse(IOUtil.isFile(dest));
		assertTrue(IOUtil.exists(source));
	}

	@Test
	void movingDirectoriesWorks() {
		String source = file3.getPath();
		String dest = "test-data";
		assertFalse(IOUtil.exists(dest));

		IOUtil.move(source, dest);
		assertTrue(IOUtil.isDirectory(dest));
		assertTrue(IOUtil.isFile(IOUtil.combine(dest, IOUtil.getFileName(file2.getPath()))));
		assertFalse(IOUtil.exists(source));

		IOUtil.move(dest, source);
		assertFalse(IOUtil.isDirectory(dest));
		assertTrue(IOUtil.exists(source));
		assertTrue(IOUtil.isFile(file2.getPath()));
	}

	@Test
	void copyingAndDeletingFilesWorks() throws IOException {
		String source = file4.getPath();
		String dest = IOUtil.combine(IOUtil.getDirectory(source), "copy.pdf");
		assertFalse(IOUtil.exists(dest));

		IOUtil.copy(source, dest);
		assertTrue(IOUtil.isFile(dest));
		assertTrue(IOUtil.exists(source));

		IOUtil.delete(dest);
		assertFalse(IOUtil.isFile(dest));
		assertTrue(IOUtil.exists(source));
	}

	@Test
	void copyingAndDeletingDirectoriesWorks() throws IOException {
		String source = file3.getPath();
		String dest = "file-copies";
		assertFalse(IOUtil.exists(dest));

		IOUtil.copy(source, dest);
		assertTrue(IOUtil.isDirectory(dest));
		assertTrue(IOUtil.isFile(IOUtil.combine(dest, IOUtil.getFileName(file2.getPath()))));
		assertTrue(IOUtil.exists(source));
		assertTrue(IOUtil.exists(file2.getPath()));

		IOUtil.delete(dest);
		assertFalse(IOUtil.isDirectory(dest));
		assertFalse(IOUtil.isFile(IOUtil.combine(dest, IOUtil.getFileName(file2.getPath()))));
		assertTrue(IOUtil.exists(source));
	}

	@Test
	void walkTreeWorks() {
		List<String> fileList = new LinkedList<>();
		IOUtil.walkTree(file3, file -> true, node -> fileList.add(node.getPath()));
		assertFalse(fileList.isEmpty());
		assertTrue(fileList.contains(file1.getPath()));
		assertTrue(fileList.contains(file4.getPath()));
	}

	@Test
	void extensionFilterAccepts() {
		IOUtil.ExtensionFilter filter = new IOUtil.ExtensionFilter(".gif, .jpeg , .jpg,.bmp");
		assertTrue(filter.accept(file1));
		assertFalse(filter.accept(file2));
		assertTrue(filter.accept(file3));
		assertFalse(filter.accept(file4));
	}

	@Test
	void patternFilterAccepts() {
		IOUtil.PatternFilter filter = new IOUtil.PatternFilter(".*from-internet.*");
		assertFalse(filter.accept(file1));
		assertTrue(filter.accept(file2));
		assertTrue(filter.accept(file3));
		assertFalse(filter.accept(file4));
	}

	@Test
	void contentTypeFilterAcceptsWildcard() {
		IOUtil.ContentTypeFilter filter = new IOUtil.ContentTypeFilter("image/*");
		assertTrue(filter.accept(file1));
		assertTrue(filter.accept(file2));
		assertTrue(filter.accept(file3));
		assertFalse(filter.accept(file4));
	}

	@Test
	void contentTypeFilterAcceptsPrecise() {
		IOUtil.ContentTypeFilter filter = new IOUtil.ContentTypeFilter("image/jpeg,application/pdf");
		assertTrue(filter.accept(file1));
		assertFalse(filter.accept(file2));
		assertTrue(filter.accept(file3));
		assertTrue(filter.accept(file4));
	}
}
