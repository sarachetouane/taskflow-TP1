import styles from './Sidebar.module.css';

interface Project {
  id: string;
  name: string;
  color: string;
}

interface SidebarProps {
  projects: Project[];
  selectedProject: string | null;
  onProjectSelect: (projectId: string) => void;
}

const Sidebar = ({ projects, selectedProject, onProjectSelect }: SidebarProps) => {
  return (
    <aside className={styles.sidebar}>
      <h2>Projets</h2>
      <ul className={styles.projectList}>
        {projects.map(project => (
          <li
            key={project.id}
            className={`${styles.projectItem} ${selectedProject === project.id ? styles.active : ''}`}
            onClick={() => onProjectSelect(project.id)}
            style={{ borderColor: project.color }}
          >
            <span className={styles.projectColor} style={{ backgroundColor: project.color }}></span>
            {project.name}
          </li>
        ))}
      </ul>
    </aside>
  );
};

export default Sidebar;
