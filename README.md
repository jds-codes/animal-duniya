# 🌿 Animal Duniya - Explore the Wild

**Animal Duniya** is a nature-inspired web application built with **Java Spring Boot**. The platform provides detailed information about various animals from around the world, featuring a colorful and user-friendly interface designed for wildlife enthusiasts.

## 🚀 Features

- **Interactive Home Page:** A beautiful, scenic landing page with a nature-friendly theme.
- **Animal Gallery (Explore):** Browse through a collection of 22+ different animals with high-quality images.
- **Detailed Information:** Each animal has its own dedicated page showing:
  - Common Name
  - Scientific Name
  - Natural Habitat
  - Detailed Description
- **Responsive Design:** Clean and modern UI that works well across different screen sizes.

## 🛠️ Technologies Used

- **Backend:** Java 17+, Spring Boot 3.x
- **Frontend Template Engine:** Thymeleaf
- **Styling:** Custom CSS3 (Nature-friendly palette)
- **Build Tool:** Maven
- **IDE:** VS Code / IntelliJ IDEA

## 📁 Project Structure

```text
src/main/java/com/animalduniya/animalduniya/
├── controller/       # Contains AnimalController for routing
├── model/            # Animal data model (POJO)
└── AnimalduniyaApplication.java  # Main entry point

src/main/resources/
├── templates/        # HTML pages (index, explore, detail)
└── static/           # CSS styles and animal images
