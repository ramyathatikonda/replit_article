package com.medical.article.controller;

import com.medical.article.model.Article;
import com.medical.article.model.Author;
import com.medical.article.model.Comment;
import com.medical.article.model.Question;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ArticleController {

    private static final List<Comment> commentsList = new ArrayList<>(Arrays.asList(
        new Comment(
            "c1",
            "Dr. Robert Thompson",
            "Cardiologist, Cleveland Clinic",
            "Excellent comprehensive review. In my practice, I've seen remarkable results with SGLT2 inhibitors in heart failure patients, even those without diabetes. The cardiovascular benefits are truly impressive and have changed how we approach management.",
            "2 days ago"
        ),
        new Comment(
            "c2",
            "Dr. Emily Watson",
            "Internal Medicine, Johns Hopkins",
            "The section on lifestyle modifications is particularly valuable. I find that combining dietary counseling with pharmacotherapy yields the best outcomes. However, patient adherence remains a significant challenge. Would love to see more discussion on practical strategies for improving compliance.",
            "3 days ago"
        ),
        new Comment(
            "c3",
            "Dr. Michael Lee",
            "Preventive Cardiology, UCLA Medical Center",
            "Great article. One point worth emphasizing: the importance of early intervention. Waiting until patients are truly 'high-risk' may miss opportunities for prevention. I advocate for aggressive risk factor modification even in intermediate-risk populations.",
            "5 days ago"
        )
    ));

    @GetMapping("/article")
    public Article getArticle() {
        List<Author> authors = Arrays.asList(
            new Author(
                "Dr. Sarah Mitchell, MD, PhD",
                "Chief of Cardiology",
                "Harvard Medical School, Massachusetts General Hospital, Boston, MA",
                "Dr. Mitchell has disclosed the following relevant financial relationships: Served as a consultant for: Pfizer; Novartis. Received research grants from: National Institutes of Health; American Heart Association."
            ),
            new Author(
                "Dr. James Chen, MD",
                "Professor of Internal Medicine",
                "Stanford University School of Medicine, Stanford, CA",
                "Dr. Chen has disclosed no relevant financial relationships."
            ),
            new Author(
                "Dr. Maria Rodriguez, MD, FACC",
                "Associate Professor of Cardiology",
                "Mayo Clinic, Rochester, MN",
                "Dr. Rodriguez has disclosed the following relevant financial relationships: Served as a speaker for: Merck; AstraZeneca. Owns stock in: Johnson & Johnson."
            )
        );

        Article article = new Article(
            "2025a1000abc",
            "Comprehensive Analysis: Novel Approaches to Cardiovascular Disease Management in High-Risk Patients",
            "Cardiology",
            "October 15, 2025",
            authors,
            "Cardiovascular disease remains the leading cause of mortality worldwide. Recent advances in pharmacological interventions and lifestyle modifications have shown promising results in reducing cardiovascular events in high-risk populations.",
            "<p>Cardiovascular disease (CVD) continues to be the primary cause of death globally, accounting for approximately 17.9 million deaths annually according to the World Health Organization. The management of CVD in high-risk patients requires a multifaceted approach combining pharmacological interventions, lifestyle modifications, and close monitoring.</p><h2>Introduction</h2><p>High-risk cardiovascular patients—defined as those with a 10-year risk of cardiovascular events exceeding 20%—require aggressive management strategies. This population typically includes individuals with diabetes mellitus, chronic kidney disease, established atherosclerotic cardiovascular disease, or multiple cardiovascular risk factors.</p><h2>Pharmacological Interventions</h2><p>Recent clinical trials have demonstrated the efficacy of several novel therapeutic approaches:</p><ul><li><strong>SGLT2 Inhibitors:</strong> Originally developed for diabetes management, sodium-glucose cotransporter-2 (SGLT2) inhibitors have shown remarkable cardiovascular benefits, reducing heart failure hospitalizations by up to 30% in high-risk patients.</li><li><strong>GLP-1 Receptor Agonists:</strong> These agents provide dual benefits of glycemic control and cardiovascular protection, with studies showing a 26% reduction in major adverse cardiovascular events.</li><li><strong>PCSK9 Inhibitors:</strong> For patients with inadequate LDL cholesterol control despite statin therapy, PCSK9 inhibitors offer an additional 50-60% reduction in LDL levels.</li></ul><h2>Lifestyle Modifications</h2><p>Evidence-based lifestyle interventions remain cornerstone therapies:</p><ul><li><strong>Mediterranean Diet:</strong> Rich in fruits, vegetables, whole grains, and healthy fats, this dietary pattern has demonstrated a 30% reduction in cardiovascular events.</li><li><strong>Regular Physical Activity:</strong> Moderate-intensity exercise for 150 minutes per week reduces cardiovascular mortality by 20-25%.</li><li><strong>Smoking Cessation:</strong> Complete tobacco cessation can reduce cardiovascular risk by 50% within 2-5 years.</li></ul><h2>Risk Stratification and Monitoring</h2><p>Advanced risk stratification tools incorporating biomarkers such as high-sensitivity troponin and natriuretic peptides enable more precise identification of high-risk individuals. Regular monitoring through:</p><ul><li>Serial lipid panels every 3-6 months</li><li>Blood pressure assessment at each visit</li><li>Annual comprehensive metabolic panels</li><li>Periodic cardiac imaging when indicated</li></ul><h2>Clinical Implications</h2><p>The integration of novel pharmacological agents with evidence-based lifestyle modifications offers unprecedented opportunities for cardiovascular risk reduction. Clinicians should adopt a personalized approach, considering individual patient characteristics, comorbidities, and preferences when designing treatment plans.</p><h2>Conclusion</h2><p>The landscape of cardiovascular disease management continues to evolve rapidly. High-risk patients benefit most from comprehensive, multidisciplinary care incorporating the latest therapeutic advances. Future research should focus on optimizing combination therapies and identifying subgroups most likely to benefit from specific interventions.</p>",
            1247,
            89
        );

        return article;
    }

    @GetMapping("/questions")
    public List<Question> getQuestions() {
        return Arrays.asList(
            new Question(
                "q1",
                "Which of the following statements regarding SGLT2 inhibitors in cardiovascular disease management is most accurate?",
                Arrays.asList(
                    "They are only effective in patients with diabetes",
                    "They have shown up to 30% reduction in heart failure hospitalizations",
                    "They primarily work by lowering blood pressure",
                    "They are contraindicated in patients with chronic kidney disease"
                ),
                "They have shown up to 30% reduction in heart failure hospitalizations",
                "SGLT2 inhibitors have demonstrated significant cardiovascular benefits beyond glycemic control, including substantial reductions in heart failure hospitalizations across various patient populations, including those without diabetes."
            ),
            new Question(
                "q2",
                "According to the article, what percentage reduction in cardiovascular events is associated with the Mediterranean diet?",
                Arrays.asList(
                    "10%",
                    "20%",
                    "30%",
                    "50%"
                ),
                "30%",
                "Clinical studies have consistently shown that adherence to a Mediterranean dietary pattern results in approximately 30% reduction in major cardiovascular events, making it one of the most effective lifestyle interventions."
            ),
            new Question(
                "q3",
                "For high-risk cardiovascular patients, how is 'high-risk' typically defined?",
                Arrays.asList(
                    "5-year risk exceeding 10%",
                    "10-year risk exceeding 20%",
                    "Lifetime risk exceeding 50%",
                    "Any patient with one cardiovascular risk factor"
                ),
                "10-year risk exceeding 20%",
                "High-risk cardiovascular patients are standardly defined as those with a calculated 10-year risk of cardiovascular events exceeding 20%, which helps guide aggressive prevention and treatment strategies."
            ),
            new Question(
                "q4",
                "Which biomarkers are mentioned for advanced risk stratification?",
                Arrays.asList(
                    "C-reactive protein and homocysteine",
                    "High-sensitivity troponin and natriuretic peptides",
                    "Fibrinogen and D-dimer",
                    "Lipoprotein(a) and apolipoprotein B"
                ),
                "High-sensitivity troponin and natriuretic peptides",
                "The article specifically identifies high-sensitivity troponin and natriuretic peptides as key biomarkers that enable more precise identification and risk stratification of high-risk cardiovascular patients."
            ),
            new Question(
                "q5",
                "What is the recommended duration of moderate-intensity exercise per week for cardiovascular risk reduction?",
                Arrays.asList(
                    "75 minutes",
                    "150 minutes",
                    "200 minutes",
                    "300 minutes"
                ),
                "150 minutes",
                "Evidence-based guidelines recommend 150 minutes of moderate-intensity physical activity per week, which has been shown to reduce cardiovascular mortality by 20-25%."
            )
        );
    }

    @GetMapping("/comments")
    public List<Comment> getComments() {
        return new ArrayList<>(commentsList);
    }

    @PostMapping("/comments")
    public Comment addComment(@RequestBody Comment comment) {
        if (comment.getAuthorName() == null || comment.getAuthorName().trim().isEmpty()) {
            throw new IllegalArgumentException("Author name is required");
        }
        if (comment.getContent() == null || comment.getContent().trim().isEmpty()) {
            throw new IllegalArgumentException("Comment content is required");
        }
        
        comment.setId("c" + System.currentTimeMillis());
        comment.setTimestamp("Just now");
        commentsList.add(0, comment);
        return comment;
    }
}
