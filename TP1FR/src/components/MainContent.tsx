import styles from './MainContent.module.css';

interface Column {
  id: string;
  title: string;
  tasks: string[];
}

interface MainContentProps {
  columns: Column[];
  selectedProject: string | null;
}

const MainContent = ({ columns, selectedProject }: MainContentProps) => {
  return (
    <main className={styles.mainContent}>
      <div className={styles.header}>
        <h2>
          {selectedProject ? `Projet sélectionné: ${selectedProject}` : 'Sélectionnez un projet'}
        </h2>
      </div>
      
      <div className={styles.columns}>
        {columns.map(column => (
          <div key={column.id} className={styles.column}>
            <h3 className={styles.columnTitle}>{column.title}</h3>
            <div className={styles.tasks}>
              {column.tasks.map((task, index) => (
                <div key={index} className={styles.task}>
                  {task}
                </div>
              ))}
            </div>
          </div>
        ))}
      </div>
    </main>
  );
};

export default MainContent;
