class BookInfo{
	private final int id;
	String name;
	String author;
	int pages;
	BookInfo(int id, String name, String author, int pages){
		this.id = id;
		this.name = name;
		this.author = author;
		this.pages = pages;
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public int getPages() {
		return pages;
	}

	public void setPages(int pages) {
		this.pages = pages;
	}

	public int getId() {
		return id;
	}

	@Override
	public String toString() {
		return  ("Name:" +name + " \nWritten By: "+ author+" \nSize: "+pages);
	}
}