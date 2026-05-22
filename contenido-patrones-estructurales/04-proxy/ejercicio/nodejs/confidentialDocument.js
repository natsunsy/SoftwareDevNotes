class ConfidentialDocument {
    constructor(title, content) {
        this.title = title;
        this.content = content;
    }

    getTitle() {
        return this.title;
    }

    displayContent() {
        return `CONTENIDO CONFIDENCIAL: ${this.content}`;
    }
}

module.exports = ConfidentialDocument;
