__Week 1: 07/10/24 - 11/10/24__

_Studying Hadoop and MapReduce/Starting project plan - 07/10/24_
I studied the Hadoop framework to understand the basics of distributed 
computing and the map and reduce functions. I reviewed some academic journals and websites 
as well as the recommended reading in the project description. 

"Google Cloud. "What is Hadoop?""
"GeeksforGeeks. "Hadoop""
"Dean, J., & Ghemawat, S. (2004). MapReduce: Simplified Data Processing on Large Clusters."
"MapReduce Tutorial. Distributed Grep Example. Apache Hadoop."

I also started working on the abstract and timeline of my project plan.

_Studying Big Data and clustering algorithms - 08/10/24_
I studied the characteristics of big data, particularly the 6V's and how Hadoops distributed 
computing is used a solution. I also studied data mining algorithms such as clustering, classification 
and K-Means.

"Maheshwari, H., & Dhir, G. (2024). Big data: Current status, challenges, and future scope"
"GeeksforGeeks. "6 V's of Big Data.""
"Rajaraman, A., & Leskovec, J. (2014). Mining of Massive Datasets."

_Completing project plan - 10/10/24_
I further researched applications of Hadoop and data mining to explore their capabilities and completed 
the remainder of my project plan.

"LinkedIn Engineering. Real-Time Analytics on Massive Log Data." 
"Murdoch, T., & Detsky, A. S. (2013). The Inevitable Application of Big Data to Health Care."

__Week 2: 14/10/24 - 18/10/24__

_Initial Setup - 15/10/24_
I installed Hadoop on my local machine using a pseudo-distributed version and began familiarising myself with the HDFS. 
I had some issues with configruing my settings for Hadoop.

_MapReduce further research - 17/10/24_
I further researched the Map and Reduce functions to prepare for designing my word count program.
I also looked at a tutorial for distributed grep on the Hadoop website.

"MapReduce Tutorial. Distributed Grep Example. Apache Hadoop" 

_Desinging Word Count - 18/10/24_
I began desiging my Map ,Reduce and Driver classes for problem 1. I used the distributed grep tutorial and Hadoop 
website to get an idea of what is needed and how to do it.

__Week 3: 21/10/23 - 25/10/24__

_Designing Distributed Grep - 22/10/24_
I began designing the Distributed Grep program by building on my knowledge of the Word Count structure. I outlined the Mapper and Reducer logic for searching and filtering lines containing specific patterns.

"MapReduce Tutorial. Distributed Grep Example. Apache Hadoop."

_Research on optimal parameter tunining 23/10/24_
I researched Hadoop configuration parameters to optimize the performance of MapReduce jobs. This included studying block size, replication factor, and the impact of combiner functions. This is to prepare for performance tuning in later stages of development.

"GeeksforGeeks. Hadoop Configuration Parameters."
"White, T. (2015). Hadoop: The Definitive Guide."

__Week 4: 04/11/24 - 08/11/24__

_Starting Word Count development - 04/11/24_
I began implementing the Mapper and Reducer classes for the Word Count program.

"MapReduce Tutorial. Word Count Example. Apache Hadoop."

_Rearch on statistics - 06/11/24_
I explored statistical concepts to integrate frequency distribution analysis into the Word Count program. This included reading about common metrics like percentiles and histograms.

"Rajaraman, A., & Leskovec, J. (2014). Mining of Massive Datasets."

__Week 5: 11/11/24 - 15/11/24__

_Completing Word Count Implementation - 12/11/24_
I finalized the implementation of the Word Count program by addressing edge cases, such as punctuation and case sensitivity in the input data. I also optimized the Reducer to merge results effectively.

_Testing Word Count - 14/11/24_
I tested the Word Count program with a larger dataset to evaluate performance and accuracy. The results aligned with expectations, though execution time could be improved. Test datasets included small text files for initial testing and synthetic datasets of log files to ensure real-world compatibility.

__Week 6: 18/11/24 - 22/11/24__

_Starting Distributed Grep Development - 21/11/24_
I started implementing the Mapper and Reducer functions for Distributed Grep. The program is designed to handle multiple pattern matches efficiently.

"MapReduce Tutorial. Distributed Grep Example. Apache Hadoop."

__Week 7: 25/11/24 - 29/11/24__

_Distributed Grep Implementation - 27/11/24_
I finalized the Distributed Grep implementation and ensured compatibility with Hadoop's job configuration parameters. 

_Testing Distributed Grep - 29/11/24_
I tested the Distributed Grep program on real-world datasets and analyzed its performance. While pattern matching was accurate, the Reducer requires minor optimizations to handle large intermediate outputs efficiently.

"Apache Hadoop Documentation. Optimizing Reducer Functions."

__Week 8: 02/12/24 - 06/12/24__
_Further testing - 03/12/24_
I continued testing both the wordcount and distributedgrep programs on a wider range of datasets. I also used the Yarn and command line outputs to monitor each job in order to find key metrics to begin optimisation.

_Interim report - 04/12/24_
I began drafting sections of my report and collating relevant information about Hadoop and my project.

_Testing optimisations - 05/12/24
I experimented, with block size and replication factor to see how they affected the cluster and then moved on to researching combiners and partitioners as well as beginning to implement them.

__Week 9: 09/12/24 - 13/12/24__
_Data visualisation - 09/12/24_
I created some data visualisations for the outputs of the wordcount and distributedgrep problems.

_Interim report - 12/12/24_
I continued working on my report and completed most sections and began proofreading as well as editing my work.

__Term 2__

__Week 1: 20/01/25 - 24/01/25__
_Researching Statistical Analysis - 20/01/25_
I researched statistical analysis, focusing on techniques like calculating minimum, maximum, median, and frequency distributions using MapReduce. 
I explored Hadoop's suitability for distributed statistical computations and referenced Mining of Massive Datasets to understand how MapReduce applies to statistical problems.

_Researching K-Means Clustering - 20/01/25_
I researched the K-Means clustering algorithm, focusing on its iterative process of updating centroids and assigning data points to clusters. 
I also explored distributed implementations of K-Means in MapReduce and reviewed its applications in real-world scenarios.

_Searching for suitable test data - 23/01/25_
I searched for relevant datasets from sources like UCI Machine Learning Repository and Kaggle. 
For clustering, I selected the Iris dataset and planned to generate some synthetic datasets for statistical analysis, such as failure-time distributions.

__Week 2: 27/01/25 - 31/01/25__   
_Researching different statistical anaylsis methods - 27/01/25_
I further researched statistical techniques, including percentiles and advanced frequency distributions. I examined their integration into the MapReduce framework and studied 
Hadoop's capabilities for distributed statistical tasks.

_Looking into frameworks for performance visualisation - 27/01/25_
I researched tools like Matplotlib, Seaborn, and Apache Ambari for visualizing results and monitoring runtime performance. 
These tools provided valuable insights into presenting the results of statistical analysis and clustering.

_Desinging mappers and reducers for statistical analysis - 30/01/25_
I began drafting the MapReduce logic for statistical analysis, defining Mapper functions to preprocess data into key-value pairs and Reducer functions 
to compute metrics such as percentiles and distributions.

__Week 3: 03/02/25 - 07/02/25__
_Researching data mining and statistical methods - 04/02/25_ 
I explored data mining concepts such as outlier detection, clustering, and frequency distribution in distributed environments. 
I revisited “Mining of Massive Datasets” and looked for further online materials to help me with my development.

_Starting implementation of statistical analysis program - 04/02/25_
Using the research, I began implementing the Mapper and Reducer classes for the statistical analysis task. 
The Mapper was designed to emit each numeric value paired with a count of 1, 
while the Reducer collected these values to compute percentiles, min, max, and median. 
For initial testing I considered using synthetic datasets generated in Python.

_Researching optimisation methods - 07/02/25_
I reviewed best practices for reducing network overhead in Hadoop jobs, including the use of combiners and adjusting the number of reducers. 
I also investigated how block size and memory parameters influence performance in MapReduce jobs.

__Week 4: 10/02/25 - 14/02/25__
_Revising wordcount for case sensitivity - 11/02/25_
I improved the word count program by adding logic to normalise case sensitivity and strip punctuation using regular expressions. 
This ensured consistent word counting.

_Compiling references for final report - 14/02/25_
I began compiling and formatting academic references and online documentation for inclusion in the final report. 
Sources included Hadoop documentation, tutorials, and relevant peer-reviewed articles on big data frameworks and statistical computing.

__Week 5: 17/02/25 - 21/02/25__
_Researching K-Means clustering - 17/02/25_ 
I deepened my understanding of the K-Means algorithm, including centroid initialisation, distance metrics, and convergence criteria. 
I studied existing MapReduce implementations and considered the challenges of adapting an iterative algorithm to Hadoop’s batch-processing model.

_Researching visualisation methods - 18/02/25_
I explored tools like Matplotlib and Seaborn in Python to visualise clustering output. I also reviewed sample visualisations for K-Means results 
and began drafting plotting scripts for synthetic 2D datasets to evaluate cluster boundaries and accuracy.

__Week 6: 24/02/25 - 28/02/25__
_Began drafting final report - 24/02/25_
I began outlining the final report, focusing on the implementation sections for Word Count and Distributed Grep. 
I structured the report to include problem introductions, development process, testing strategies, and challenges.

_Began designing K-Means clustering algorithm - 25/02/25_
I started designing the Mapper and Reducer logic for K-Means. The design involved emitting each point with the ID of its nearest centroid 
and calculating the average of grouped points to derive new centroids. 
I also outlined how the driver class would handle iterations.

__Week 7: 10/03/25 - 14/03/25__
_Implementing statistical analysis mapper and reducer - 12/03/25_
I completed the StatsMapper and StatsReducer classes. The reducer logic was refined to compute percentiles and order statistics after collecting all values. 
I included a cleanup phase for final summary statistics like min, max, median, and percentile estimates.

_Working on final report 13/03/25_
I focused on the background theory section and tried to collate all my findings as clearly as possible. 

__Week 8: 24/03/25 - 28/03/25__
_Working on final report - 24/03/25_
This week was primarily spent enhancing the report. I revised content, added figures, formatted citations, and began integrating feedback from initial reviews.

__Week 9: 31/03/25 - 04/04/25__
_Starting implementation of K-Means clustering algorithm - 01/04/25_
I began coding the KMeansMapper and KMeansReducer classes. I added logic to read centroids from HDFS, compute distances, and emit cluster assignments. 
The reducer calculated new centroids by averaging the x and y values of each cluster.

_Working on final report - 02/04/25_
I updated the K-Means section with design diagrams and a walkthrough of the iterative process, 
including convergence checking and file management between iterations.

__Week 10: 07/04/25 - 11/04/25__
_Implementing K-Means clustering algorithm - 9/04/25_
I finalised the KMeansDriver class, enabling it to run multiple iterations and check for convergence using file comparison logic. 
The program was successfully tested on synthetic datasets.

_Aggregating optimal program configuration - 9/04/25_
I reviewed Hadoop configuration parameters such as block size, number of reducers, memory allocation and documented optimal settings for each problem type, 
based on job performance and system resource usage.

_Finalising report - 10/04/25_ 
I completed the final sections of the report, including reflections, bibliography, and appendices. I proofread the document thoroughly, 
ensuring technical accuracy and clarity of writing before final submission.
